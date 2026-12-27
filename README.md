# analyseWriter
L'application analyse et note les fichiers de traitement de texte au format ODF des étudiants. Le format natif des suites de bureautique, LibreOffice, OpenOffice, Trio Office).

Tutoriels : https://artoistv.univ-artois.fr/video/4334-presentation-analysewriter/

Cette application permet d’évaluer un très grand nombre de fichiers réalisés par des étudiants en suivant les consignes du fichier d’analyse. Elle permet de facilité l'importation des notes et des feedbacks des étudiants sur Moodle.

## Version 4.5.7

AnalyseWriter est une application Java avec une interface graphique. Le code source de cette version se trouve dans `src`. Les exécutables déjà présents dans le dépôt correspondent à des versions antérieures.

Pour compiler et lancer le projet dans Eclipse, installez un JDK 19, puis importez le dossier du dépôt avec **File → Import → Existing Projects into Workspace**. Les bibliothèques nécessaires se trouvent dans `libs`. La classe de lancement est `analyseWriter.fenetres.mainApp`.


## analyseWriter permet :

    • d’analyser les fichiers des étudiants et de les évaluer (barème numérique ou alphabétique).
    • de comparer les modifications dans les fichiers. Cela permet de faire correspondre dans différents fichiers les mêmes modifications qui se sont déroulées au même moment avec le même éditeur.
    • de générer des comptes-rendus pour chaque fichier. Les comptes-rendus permettent aux étudiants d’identifier leurs erreurs.
    • De générer des archives au format ZIP contenant tous les feedbacks (comptes-rendus) des étudiants. Ces archives peuvent être utilisées sur Moodle. Elles permettent d’importer tous les feedbacks (comptes-rendus) des étudiants. 
    • d’importer les notes des étudiants et diverses informations dans un fichier au format CSV. Les notes peuvent être alors importer dans le carnet de note du CMS Moodle.
    • de générer des fichiers d’analyses pour créer ses propres évaluations.
