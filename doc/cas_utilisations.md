||   Charger des données|
|---|---|
|Systeme|classification|
|Cas d'utilisation|charger un jeu de données|
|Acteur principal|utilisateur|
|Acteur secondaire|systeme|
|Garantie en cas de succes|le jeu de données est chargé et le modele est pret a etre chargé|
|Scenario nominal|1. L'utilisateur selectionne un fichier|
||2. Le systeme charge le jeu de données (et construit le modele?)|
|Scenario secondaire|Si l'utilisateur selectionne un fichier invalide, le systeme annule le chargement, et renvoie l'utilisateur au choix du fichier|

|| Visualiser les données |
|---|---|
|Système|Classification|
|Cas d'utilisation|Visualiser les données|
|Préconditions|Il y a des données entrées|
|Acteur principal|L'utilisateur|
|Acteur secondaire|Le Système|
|Garantie en cas de succès|Affichage d'un repère 2 dimensions avec les informations choisies|
|Scénario nominal|1. L'utilisateur sélectionne l'option "Afficher les données"|
||2. Le système affiche un formulaire où sélectionner deux champs à faire apparaître dans le repère à coté du graphique|
||3. L'utilisateur remplit le formulaire et valide|
||4. Le système affiche un repère avec les noms des champs en ordonnée et abscisse, et les points associés aux données|
||5. L'utilisateur clique sur un point ou le survole|
||6. Le système affiche les données concernant ce point|
||7. L'utilisateur peut afficher la robustesse (si elle a déjà été calculée)|
|Scénario alternatif|5A1. L'utilsateur remplit et valide à nouveau le formulaire de changement de colonne|
||5A2. Retour à l'étape 4 du scénario nominal|

||Entrée manuelle de donnée|
|---|---|
|Système|Classification|
|Cas d'utilisation|Entrer une donnée manuellement|
|Acteur principal|L'utilisateur|
|Garantie en cas de succès|Ajout de la donnée|
|Scénario nominal|1. L'utilsateur sélectionne "Ajouter une donnée"|
||2. Le système affiche un formulaire contenant tous les champs nécessaires à remplir|
||3. L'utilisateur remplit le formulaire et valide|
||4. Le système affiche un récapitulatif|
||5. L'utilisateur valide le récapitulatif|
||6. Le système ajoute la donnée à son jeu de données|
|Scénarios alternatifs|A(5)1. L'utilsateur refuse le récapitualif|
||A(5)2. Le système affiche à nouveau le formulaire mais avec les données précédemment enrtées|
||A(5)3. Retour à l'étape 3 du scénario nominal|

||Construire le modèle|
|---|---|
|Système|Classification|
|Cas d'utilisation|Construire le modèle|
|Préconditions|Un fichier d'apprentissage est fourni|
|Acteur principal|Le système|
|Scénario nominal|1. L'utilisateur sélectionne l'option "Construire le modèle"|
||2. Le système affiche un formulaire qui demande le fichier d'apprentissage|
||3. L'utilisateur le remplit et valide|
||4. Le système ajoute les données dans son système graĉe au fichier d'apprentissage|

||Classifier|
|---|---|
|Système|Classification|
|Cas d'utilisation|Classifier|
|Préconditions|Il y a un fichier de test|
|Acteur principal|Le système|
|Garantie en cas de succès|Affichage de la robustesse|
|Scénario nominal|1. L'utilisateur sélectionne l'option "Classifier"|
||2. Le système affiche un formulaire qui demande le fichier de test|
||3. L'utilisateur le remplit et valide|
||4. Le système charge le fichier CSV de test|
||5. Le système effectue les test et calcule un pourcentage (ex: 18 bonnes estimations / 20) et calcule ainsi son pourcentage de robustesse|
||6. Le système stocke son pourcentage de robustesse et l'affiche|