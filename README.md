<div align="center">
  <img src="src/resources/accueil.png" alt="AnalyseWriter — Évaluer les mises en forme des documents ODF" width="514">

  # AnalyseWriter

  

  **Évaluer les compétences en traitement de texte et restituer un commentaire détaillé à chaque étudiant**

 
  ![Version 4.5.7](https://img.shields.io/badge/version-4.5.7-234d80)
  ![Format ODT](https://img.shields.io/badge/format-ODT-168a43)
  ![Java 19](https://img.shields.io/badge/Java-19-orange)
  ![Interface Swing](https://img.shields.io/badge/interface-Swing-356ca5)
   <img src="docs/drapeau-fr.png" alt="Drapeau français" width="24" height="16"> **Français**
</div>

[![Documentation](https://img.shields.io/badge/Documentation-Guide%20utilisateur-355F91?style=for-the-badge)](https://github.com/1-pablo-rodriguez/analyseWriter/wiki)

AnalyseWriter est un logiciel libre développé par **Pablo Rodriguez** à l’Université d’Artois pour corriger les travaux de traitement de texte au format **OpenDocument Text (`.odt`)**. À partir d’un document de référence, l’enseignant choisit les critères, attribue les points et lance la correction d’un ensemble de remises. Chaque étudiant peut recevoir un feedback HTML qui détaille les résultats.

## Contexte pédagogique

Un même rendu peut être obtenu avec un style de paragraphe, du formatage direct ou des sauts et espaces saisis à la main. AnalyseWriter peut examiner la structure qui produit le résultat visible. Un exercice peut ainsi attribuer des points au texte d’un titre, à l’usage du style demandé et à sa place dans le document.

## Fonctionnement

| Étape | Action |
|---|---|
| Préparer le document de référence | Créer dans Writer un fichier `.odt` qui illustre les compétences à évaluer. |
| Générer le fichier d’analyse | Ouvrir **Créer ou modifier un fichier d’analyse**, puis utiliser **Générer un nouveau fichier d’analyse** (`Ctrl+N`). AnalyseWriter présente les éléments du document dans une arborescence. |
| Définir les critères | Activer les éléments à corriger, choisir les attributs ou le contenu à comparer, puis attribuer les points et les tolérances. |
| Configurer et enregistrer | Définir le titre, le barème, le coefficient de progression et les contrôles utiles. Enregistrer l’évaluation dans la base ou exporter le fichier d’analyse XML. |
| Corriger les remises | Charger l’évaluation, sélectionner le dossier des documents `.odt` et, si nécessaire, une liste d’étudiants. Lancer la correction. |
| Restituer | Consulter le résultat dans la fenêtre d’évaluation et récupérer les feedbacks HTML, leur archive ZIP ou le CSV des notes selon les options choisies. |

À la première utilisation, la base locale est vide. Créez une évaluation depuis un document de référence ou importez un fichier d’analyse XML existant.

### Parcours d’une évaluation

```mermaid
flowchart TD
    subgraph P["Préparation de l’évaluation"]
        ODT["Document de référence ODT"] --> XML["Génération du fichier d’analyse XML"]
        XML --> C["Critères, points et propriétés"]
        C --> BASE[("Base des évaluations")]
    end

    subgraph E["Correction"]
        REMISES["Dossier des remises ODT"] --> CORRECTION["Évaluation automatique"]
        CORRECTION --> NOTE["Calcul de la note"]
    end

    BASE --> CORRECTION
    C -.-> CORRECTION
    LISTE["Liste des étudiants issue d’un CSV"] -.-> CORRECTION

    subgraph R["Restitution"]
        NOTE --> BILAN["Résultats dans AnalyseWriter"]
        NOTE -.-> HTML["Feedbacks individuels HTML"]
        HTML -.-> ZIP["Archive ZIP des feedbacks"]
        NOTE -.-> CSV["Fichier CSV des notes"]
    end

    ZIP -.-> MOODLE["Importation dans Moodle"]
    CSV -.-> MOODLE

    style P fill:#233e63,stroke:#80a9de,color:#ffffff,stroke-width:2px
    style E fill:#254c3c,stroke:#80bb94,color:#ffffff,stroke-width:2px
    style R fill:#60431f,stroke:#e0b56c,color:#ffffff,stroke-width:2px
    style MOODLE fill:#49355f,stroke:#b79cdb,color:#ffffff,stroke-width:2px
```

Les flèches en pointillé indiquent les actions facultatives, dont la correction depuis un fichier d’analyse chargé directement, sans passer par la base.

## Ce qui peut être évalué

| Domaine | Exemples de critères |
|---|---|
| Contenu et structure | Titres, paragraphes, sections, ordre des éléments, nombre de paragraphes, présence et emplacement d’un contenu. |
| Styles et formatage | Nom d’un style, style hérité, propriétés d’un style de paragraphe, formatage direct, taille et couleur de la police, alignement, retraits, bordures et tabulations. |
| Mise en page | Styles et nombre de pages, marges, en-têtes et pieds de page, numéros de page, sauts de page ou de colonne, paragraphes vides. |
| Objets et références | Tableaux, cadres et images, ancrage et position dans la page, numérotation des chapitres, séquences, table des matières, table des illustrations et bibliographie. |
| Champs et métadonnées | Champs personnalisés, titre, auteur initial, dernier auteur et propriété personnalisée `Sujet`. |

### Choisir comment retrouver et comparer un élément

Dans l’arborescence, on peut activer un élément seul ou une branche entière. Selon l’élément, la recherche peut se faire par index, contenu exact, texte le plus proche ou numéro de la page d’ancrage. La fenêtre **Attributs** affiche les propriétés Writer que l’enseignant peut noter. L’option **Tout le contenu** permet de comparer le texte d’un élément. Les commandes de totalisation affichent les points prévus pour une partie ou pour l’ensemble de l’exercice.

Un critère XML associe une valeur attendue à un nombre de points avec le signe `‽`. Les boutons de l’éditeur permettent d’ajouter les opérateurs sans les saisir à la main.

| Critère | Condition pour gagner les points |
|---|---|
| `A4‽2` | La valeur est exactement `A4`. |
| `A4¦Lettre‽2` | L’une des deux valeurs proposées est acceptée. |
| `11pt→13pt‽2` | La taille se trouve entre 11 et 13 points. |
| `source×auteur‽2` | Le texte contient les deux fragments. |
| `†‽2` | La valeur est renseignée, quelle que soit sa formulation. |

D’autres modes permettent d’ignorer les espaces, de comparer des textes normalisés ou de régler un seuil de similitude. Les paramètres du fichier d’analyse permettent aussi de définir les tolérances de couleur sur les canaux RVB. Un nœud `OU` permet d’accepter plusieurs solutions portant sur des éléments de la structure.

## Calcul de la note

Les critères réussis rapportent les points définis dans le fichier d’analyse. Chaque partie peut avoir un poids. AnalyseWriter calcule le rapport entre les points gagnés pondérés et les points possibles pondérés, puis applique le coefficient de progression.

**Note = barème × (proportion de points pondérés obtenus)<sup>coefficient de progression</sup>**

Avec 75 % de réussite et un barème sur 20, le coefficient 1 donne **15 / 20**, et le coefficient 2 donne **11,25 / 20**. L’évaluation peut aussi utiliser une notation **A à E**.

## Feedbacks et export des résultats

Le feedback individuel peut présenter la note, les points et la réussite par partie ou par page, ainsi que le détail des critères réussis et des erreurs. L’enseignant peut organiser le rapport avec un sommaire, des titres, des informations et des séparations. Il peut aussi associer au sujet un commentaire et des liens vers la consigne ou une aide.

La fenêtre d’évaluation permet de choisir ce qui sera généré et affiché. Les remises peuvent être placées directement dans un dossier ou dans des sous-dossiers nominatifs, notamment ceux d’un export Moodle.

- **Feedback HTML** à distribuer individuellement, avec note et détails configurables.
- **Archive ZIP** pour restituer les feedbacks dans Moodle.
- **CSV des notes** à ouvrir dans un tableur ou à importer dans le carnet de notes de Moodle. Une liste d’étudiants chargée depuis un CSV permet de faire le rapprochement avec les identifiants.

## Contrôles sur les documents remis

Le fichier d’analyse peut demander la présence de la propriété `Sujet`, une date de création conforme à celle du document distribué, un auteur initial donné ou le suivi des modifications. Les options permettent aussi de fixer la date de début d’un contrôle et de limiter le nombre d’auteurs relevés.

Quand le suivi des modifications est disponible, AnalyseWriter peut rechercher des concordances entre les historiques des copies et signaler des séries d’opérations simultanées ou un nombre de modifications inférieur au seuil fixé. Le contrôle écrit un rapport `Verif.xml` dans le dossier d’analyse. Selon les réglages, un contrôle peut avoir une incidence sur la note. Les signalements sont à examiner avec le document et son contexte.

## Gestion des évaluations et des listes

- **Évaluations** — Enregistrer, recharger, renommer, importer ou extraire une évaluation XML. La fenêtre de gestion permet aussi de sélectionner une autre base, d’en importer des évaluations et de créer une sauvegarde.
- **Listes d’étudiants** — Importer un CSV, sélectionner une liste enregistrée, compléter ou corriger les fiches et retirer une liste. Les paramètres permettent d’associer les colonnes du fichier au nom, au prénom, à l’adresse électronique et à l’identifiant étudiant.

## Compatibilité et lancement

Les documents de référence et les remises attendus par AnalyseWriter sont au format `.odt`, notamment celui utilisé par LibreOffice Writer. La **V4.5.7** est disponible sous forme de code source dans ce dépôt. Les exécutables historiques correspondent aux versions antérieures.

Si la génération d’un feedback s’interrompt sur un document sans date de dernière modification, ouvrez une copie dans Writer, modifiez-la et enregistrez-la avant de relancer l’essai.

1. Installez un **JDK 19** et récupérez ce dépôt.
2. Dans Eclipse, ouvrez **File → Import → Existing Projects into Workspace** et sélectionnez le dossier du dépôt.
3. Lancez `analyseWriter.fenetres.mainApp` avec **Run As → Java Application**. Les bibliothèques nécessaires sont dans [`libs`](libs/).

## Documentation

- [Guide utilisateur en français](https://github.com/1-pablo-rodriguez/analyseWriter/wiki)
- [Présentation vidéo d’AnalyseWriter sur Artois TV](https://artoistv.univ-artois.fr/video/4334-presentation-analysewriter/)
- [Documentation PDF du projet](documentation%20analyseWriter.pdf)
- [AnalyseCalc, le projet associé pour évaluer les classeurs ODS](https://github.com/1-pablo-rodriguez/analyseCalc)

## Contribution et licence

**Auteur et développeur — Pablo Rodriguez, Université d’Artois.**

Pour signaler un problème, indiquez la version, les étapes qui déclenchent le problème et, si possible, joignez un document de démonstration anonymisé. [Issues sur GitHub](https://github.com/1-pablo-rodriguez/analyseWriter/issues)

[Licence du dépôt](LICENSE)
