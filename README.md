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

[![Télécharger la dernière version pour Windows](https://img.shields.io/badge/T%C3%A9l%C3%A9charger-Windows-0078D4?style=for-the-badge)](https://github.com/1-pablo-rodriguez/analyseWriter/releases/latest)

[![Documentation](https://img.shields.io/badge/Documentation-Guide%20utilisateur-355F91?style=for-the-badge)](https://github.com/1-pablo-rodriguez/analyseWriter/wiki)

AnalyseWriter est un logiciel libre développé par **Pablo Rodriguez** à l’Université d’Artois pour corriger les travaux de traitement de texte au format **OpenDocument Text (`.odt`)**. À partir d’un document de référence, l’enseignant choisit les critères, attribue les points et lance la correction d’un ensemble de remises. Chaque étudiant peut recevoir un feedback HTML qui détaille les résultats.

## Contexte pédagogique

Dans un enseignement du traitement de texte, deux documents peuvent se ressembler à l’écran tout en étant construits différemment. Un titre peut être mis en forme à la main ou à l’aide d’un style de paragraphe. Une table des matières peut être saisie ligne par ligne ou générée automatiquement à partir des titres. AnalyseWriter permet d’évaluer ces choix de mise en forme et de structuration à partir de critères définis par l’enseignant.

Le logiciel a été conçu pour accompagner les travaux dirigés et les évaluations à **l’Université d’Artois**, notamment en histoire et en administration économique et sociale (AES). Dans un exercice de publipostage en AES, les deux outils peuvent être utilisés ensemble. AnalyseCalc évalue le classeur qui sert de source de données, tandis qu’AnalyseWriter évalue le modèle de document Writer.

<p align="center">
  <img src="docs/Université_Artois.svg" alt="Logo de l’Université d’Artois">
</p>

- **Pour l’enseignant**, définir un barème précis, appliquer les mêmes critères à toutes les remises et repérer les difficultés récurrentes dans une promotion.
- **Pour l’étudiant**, comprendre la note obtenue, voir quels critères sont réussis et identifier les compétences à retravailler.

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

### Parcours d'une évaluation


```mermaid
flowchart TD

    subgraph P["1. Préparation de l'évaluation"]
        A@{ img: "https://raw.githubusercontent.com/1-pablo-rodriguez/analyseWriter/4.0.2/docs/odt.svg", label: "Document de correction ODT", pos: "b", h: 60, constraint: "on" }

        B["Génération du fichier d'analyse XML"]

        X@{ img: "https://raw.githubusercontent.com/1-pablo-rodriguez/analyseWriter/4.0.2/docs/xml.svg", label: "Fichier d'analyse XML", pos: "b", h: 60, constraint: "on" }

        C["Sélection des critères et attribution des points"]

        Z[("Base de données des évaluations")]

        A --> B
        B --> X
        X --> C
        C --> Z
    end

    subgraph E["2. Préparation de la liste des étudiants"]
        H@{ img: "https://raw.githubusercontent.com/1-pablo-rodriguez/analyseWriter/4.0.2/docs/csv.svg", label: "Fichier CSV des étudiants", pos: "b", h: 60, constraint: "on" }

        N[("Base de données des listes d'étudiants")]

        H --> N
    end

    subgraph Q["3. Correction et notation"]
        D["Évaluation automatique des documents ODT"]
        F["Notation manuelle POINTSPLUS facultative"]
        G["Calcul de la note finale"]

        D --> G
        F -.-> G
    end

    T@{ img: "https://raw.githubusercontent.com/1-pablo-rodriguez/analyseWriter/4.0.2/docs/moodle.svg", label: "Téléchargement des travaux depuis Moodle", pos: "b", h: 60, constraint: "on" }

    M@{ img: "https://raw.githubusercontent.com/1-pablo-rodriguez/analyseWriter/4.0.2/docs/dossier.svg", label: "Dossier contenant les documents ODT des étudiants", pos: "b", h: 60, constraint: "on" }

    Z --> D
    N -.-> D
    T -.-> M
    M --> D
    C -.-> D

    subgraph R["4. Résultats de l'évaluation"]

        K@{ img: "https://raw.githubusercontent.com/1-pablo-rodriguez/analyseWriter/4.0.2/docs/zip.svg", label: "Feedbacks HTML dans une archive ZIP", pos: "b", h: 60, constraint: "on" }

        I@{ img: "https://raw.githubusercontent.com/1-pablo-rodriguez/analyseWriter/4.0.2/docs/csv.svg", label: "Fichier CSV des notes", pos: "b", h: 60, constraint: "on" }

        J["Bilan statistique dans analyseWriter"]

        G -.-> K
        G --> I
        G --> J
    end

    L@{ img: "https://raw.githubusercontent.com/1-pablo-rodriguez/analyseWriter/4.0.2/docs/moodle.svg", label: "Importation dans Moodle", pos: "b", h: 60, constraint: "on" }

    K -.-> L
    I -.-> L

    %% Couleurs des différentes phases
    style P fill:#233e63,stroke:#80a9de,color:#ffffff,stroke-width:2px
    style E fill:#49355f,stroke:#b79cdb,color:#ffffff,stroke-width:2px
    style Q fill:#254c3c,stroke:#80bb94,color:#ffffff,stroke-width:2px
    style R fill:#60431f,stroke:#e0b56c,color:#ffffff,stroke-width:2px

    %% Mise en évidence de Moodle
    style T fill:#7c3c1b,stroke:#f1a66e,color:#ffffff,stroke-width:2px
    style L fill:#7c3c1b,stroke:#f1a66e,color:#ffffff,stroke-width:2px

    %% Mise en évidence de la génération du fichier XML
    style B fill:#ffd166,stroke:#e69500,color:#302000,stroke-width:3px,font-weight:bold
```

Les flèches en pointillé indiquent les commandes facultatives.

Le fichier d'analyse définit ce qui est évalué et le nombre de points attribué à chaque critère. Il peut être réutilisé d'une année à l'autre ou adapté à un autre exercice. Le fichier writer de correction sert à construire ce fichier, puis les fichiers writer rendus par les étudiants sont comparés aux critères définis.

Le fichier d'analyse permet également de personnaliser le feedback grâce aux nœuds de communication, qui peuvent contenir des explications, des illustrations et des captures d'écran. Des titres peuvent être associés aux différentes parties de l'évaluation afin de structurer les résultats présentés à l'étudiant.

Il contient aussi les propriétés de sécurité et de contrôle des classeurs remis, notamment la présence du suivi des modifications, l'auteur initial du fichier, la date de création, la date minimale des modifications et la durée minimale d'édition. L'enseignant configure ces contrôles selon les conditions de l'évaluation.

## Ce qui peut être évalué

| Domaine | Exemples de critères |
|---|---|
| Contenu et structure | Titres, paragraphes, sections, ordre des éléments, nombre de paragraphes, présence et emplacement d’un contenu. |
| Styles et formatage | Nom d’un style, style hérité, propriétés d’un style de paragraphe, formatage direct, taille et couleur de la police, alignement, retraits, bordures et tabulations. |
| Mise en page | Styles et nombre de pages, marges, en-têtes et pieds de page, numéros de page, sauts de page ou de colonne, paragraphes vides. |
| Objets et références | Tableaux, cadres et images, ancrage et position dans la page, numérotation des chapitres, séquences, table des matières, table des illustrations et bibliographie. |
|Les paragraphes ou textes conditionnels | Les conditions d'affichage ou de masquage du texte. |
| Les sections | Les différents paramètres des sections et conditions. |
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

![Exemple de feedback AnalyseWriter anonymisé avec des notes fictives](docs/feedback%20analyseWriter.png)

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
