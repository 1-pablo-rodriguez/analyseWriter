package analyseWriter.MEPTL;

import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;
import java.util.ArrayList;
import java.util.List;

import cXML.node;

/** Navigation et réglages de lecture du feedback HTML autonome. */
final class NavigationFeedback {
    private NavigationFeedback() {}

    static final String BANDEAU = chargerBandeau();

    private static String chargerBandeau() {
        try (InputStream png = NavigationFeedback.class.getResourceAsStream("/resources/accueil.png")) {
            if (png == null) return "";
            return "<img class=\"bandeau-feedback\" alt=\"AnalyseWriter\" width=\"514\" height=\"126\""
                    + " src=\"data:image/png;base64," + Base64.getEncoder().encodeToString(png.readAllBytes()) + "\">";
        } catch (IOException e) {
            System.err.println("Bandeau du feedback indisponible : " + e.getMessage());
            return "";
        }
    }

    record Partie(String titre, String html) {
        String contenu(int numero) {
            return "<details class=\"partie-feedback\" id=\"partie-feedback-" + numero + "\">"
                    + "<summary>" + echapper(titre) + "</summary><div class=\"contenu-partie\">"
                    + html + "</div></details>\n";
        }
    }

    static List<Partie> parties(node evaluation) {
        List<Partie> parties = new ArrayList<>();
        for (node rubrique : evaluation.getNodes()) {
            if (!rubrique.isClose()) continue;
            String html = HTML.Table(rubrique);
            if (!html.isEmpty()) {
                parties.add(new Partie(titre(rubrique, rubrique.getNomElt(), "titre", "titre1", "titre2", "titre3"), html));
            }
        }
        return parties;
    }

    static String titre(node source, String defaut, String... attributs) {
        for (String attribut : attributs) {
            String valeur = source.getAttributs().get(attribut);
            if (valeur != null && !valeur.isBlank() && !"?".equals(valeur) && !"null".equals(valeur)) {
                return valeur;
            }
        }
        return defaut;
    }

    static String echapper(String texte) {
        return texte == null ? "" : texte.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }

    static void ecrire(StringBuilder html, String titre, boolean synthese, List<Partie> parties) {
        html.append("<header class=\"navigation-feedback\" id=\"navigation-feedback\">\n")
            .append("<h1>").append(echapper(titre)).append("</h1>\n")
            .append("<nav aria-label=\"Navigation du feedback\">\n");
        if (synthese) {
            html.append("<a href=\"#synthese-feedback\">Sommaire</a>\n");
        } else {
            html.append("<a href=\"#resultat-feedback\">Résultat</a>\n");
        }
        if (!parties.isEmpty()) {
            html.append("<details id=\"menu-titres-feedback\"><summary>Titres</summary><ul>\n");
            for (int i = 0; i < parties.size(); i++) {
                html.append("<li><a href=\"#partie-feedback-").append(i).append("\">")
                    .append(echapper(parties.get(i).titre())).append("</a></li>\n");
            }
            html.append("</ul></details>\n");
            html.append("""
                <div id="commandes-parties" role="group" aria-label="Affichage des sections" hidden>
                  <button type="button" id="replier-sections">Tout replier</button>
                  <button type="button" id="developper-sections">Tout développer</button>
                </div>
                """);
        }
        html.append("""
                <div id="commandes-texte" role="group" aria-label="Taille du texte" hidden>
                  <button type="button" id="texte-plus-petit" aria-label="Diminuer la taille du texte" title="Diminuer la taille du texte">A−</button>
                  <button type="button" id="texte-plus-grand" aria-label="Augmenter la taille du texte" title="Augmenter la taille du texte">A+</button>
                </div>
              </nav>
            </header>
            """);
    }

    static final String STYLE = """
        <style>
          html { scroll-padding-top: var(--hauteur-navigation, 8rem); }
          body { margin: 0; padding: 1rem; font: 1rem/1.45 system-ui, sans-serif; color: #172b45; background: #f6f8fb; }
          .navigation-feedback { position: sticky; top: 0; z-index: 5; margin-bottom: 1rem; padding: .5rem .65rem;
            display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: .45rem .8rem;
            background: #a6d9fc; border: 1px solid #70b1e6; border-radius: .55rem; color: #234d80; }
          .navigation-feedback h1 { margin: 0; font-size: 1.25rem; overflow-wrap: anywhere; min-width: 0; }
          .navigation-feedback nav,
          .navigation-feedback [role=group]:not([hidden]) { display: flex; flex-wrap: wrap; align-items: center; gap: .3rem; }
          .navigation-feedback nav > a, .navigation-feedback nav summary, .navigation-feedback button {
            display: inline-block; margin: 0; padding: .35rem .55rem; border: 1px solid #b6cce6;
            border-radius: .35rem; background: #fff; color: #234d80; font: inherit; font-weight: 700;
            text-decoration: none; line-height: 1.3; cursor: pointer; }
          .navigation-feedback button:disabled { opacity: .55; cursor: default; }
          #menu-titres-feedback { position: relative; }
          #menu-titres-feedback summary { color: white; background: #234d80; }
          #menu-titres-feedback summary::after { content: ' ▾'; }
          #menu-titres-feedback ul { position: absolute; z-index: 1; left: 0; top: 100%; margin: .25rem 0 0;
            min-width: 12rem; width: max-content; max-width: min(24rem, 75vw); max-height: 50vh; overflow: auto;
            padding: .4rem; border: 1px solid #b6cce6; border-radius: .4rem; background: white; list-style: none;
            transform: translateX(var(--decalage-menu, 0px)); box-shadow: 0 .25rem .75rem #17304a26; }
          #menu-titres-feedback li a { display: block; padding: .3rem .4rem; margin: 0; color: #234d80;
            text-decoration: none; overflow-wrap: anywhere; }
          #menu-titres-feedback li a:hover, #menu-titres-feedback li a:focus-visible { background: #e5f0ff; }
          #feedback-contenu .header, .partie-feedback { border: 1px solid #b6cce6; border-radius: .6rem; }
          .bloc-note-feedback { float: right; width: min(45%, 514px); margin: 0 0 .7rem 1rem; text-align: center; }
          .bloc-note-feedback:empty { display: none; }
          .bloc-note-feedback img, .bloc-note-feedback svg { display: block; max-width: 100%; height: auto; margin: 0 auto; }
          #feedback-contenu .header .note-feedback { margin: .55rem 0 0; font-size: 2rem; color: #b12222; }
          .proportion-feedback { display: inline-flex; align-items: center; gap: .45em; white-space: nowrap; }
          .secteur-feedback { display: inline-block; width: 1.2em; height: 1.2em; border-radius: 50%;
            border: 1px solid #687c91; background: conic-gradient(#4caf69 0 var(--proportion), #f09a9a var(--proportion) 100%); }
          #feedback-contenu .header { background: #e8f1fb; display: flow-root; overflow-wrap: anywhere; }
          .partie-feedback { margin-block: .7rem; background: #fff; }
          .partie-feedback > summary { padding: .55rem .75rem; background: #e8f1fb; color: #234d80;
            border-radius: .55rem; font-weight: 700; cursor: pointer; overflow-wrap: anywhere; }
          .contenu-partie { padding: 0 .35rem .65rem; overflow: auto; }
          #feedback-contenu td { overflow-wrap: anywhere; }
          #feedback-contenu p.p1, #feedback-contenu p.p4 { white-space: pre-wrap; }
          #feedback-contenu .footer { position: static; padding: .6rem 0; background: transparent; }
          @media (max-width: 600px) {
            body { padding: .45rem; }
            #feedback-contenu .header { padding: .7rem; }
            .bloc-note-feedback { float: none; width: min(100%, 514px); margin: 0 auto .8rem; }
          }
        </style>
        """;

    static final String SCRIPT = """
        <script>
        (() => {
          const barre = document.getElementById('navigation-feedback');
          const menu = document.getElementById('menu-titres-feedback');
          const sections = document.querySelectorAll('details.partie-feedback');
          const racine = document.documentElement;
          const plusPetit = document.getElementById('texte-plus-petit');
          const plusGrand = document.getElementById('texte-plus-grand');
          let taille = 100;
          function ajusterBarre() {
            racine.style.setProperty('--hauteur-navigation', Math.ceil(barre.offsetHeight + 8) + 'px');
            if (!menu?.open) return;
            const liste = menu.querySelector('ul');
            liste.style.setProperty('--decalage-menu', '0px');
            const depassement = Math.max(0, liste.getBoundingClientRect().right - barre.getBoundingClientRect().right);
            liste.style.setProperty('--decalage-menu', -Math.ceil(depassement) + 'px');
          }
          function changerTaille(pas) {
            taille = Math.max(80, Math.min(160, taille + pas));
            racine.style.fontSize = taille + '%';
            plusPetit.disabled = taille === 80;
            plusGrand.disabled = taille === 160;
            ajusterBarre();
          }
          function ouvrirAncre(hash) {
            if (!hash || hash.length < 2) return;
            let id;
            try { id = decodeURIComponent(hash.slice(1)); } catch { return; }
            const cible = document.getElementById(id);
            const partie = cible?.closest('details.partie-feedback');
            if (partie) partie.open = true;
            return cible;
          }
          plusPetit.addEventListener('click', () => changerTaille(-10));
          plusGrand.addEventListener('click', () => changerTaille(10));
          document.getElementById('commandes-texte').hidden = false;
          if (sections.length) {
            document.getElementById('replier-sections').addEventListener('click', () =>
              sections.forEach(section => { section.open = false; }));
            document.getElementById('developper-sections').addEventListener('click', () =>
              sections.forEach(section => { section.open = true; }));
            document.getElementById('commandes-parties').hidden = false;
          }
          menu?.addEventListener('toggle', ajusterBarre);
          document.addEventListener('click', event => {
            const lien = event.target.closest('a[href^="#"]');
            if (lien) ouvrirAncre(lien.hash);
            if (menu?.open && (!menu.contains(event.target) || lien)) {
              menu.open = false;
              if (lien && menu.contains(lien)) menu.querySelector('summary').focus();
            }
          });
          document.addEventListener('keydown', event => {
            if (event.key === 'Escape' && menu?.open) {
              menu.open = false;
              menu.querySelector('summary').focus();
            }
          });
          window.addEventListener('hashchange', () => ouvrirAncre(location.hash)?.scrollIntoView());
          window.addEventListener('resize', ajusterBarre);
          if (typeof ResizeObserver !== 'undefined') new ResizeObserver(ajusterBarre).observe(barre);
          ajusterBarre();
          ouvrirAncre(location.hash)?.scrollIntoView();
        })();
        </script>
        """;
}
