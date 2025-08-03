# Compte rendu de la SAÉ 3.02 Classifiacation

## L'équipe :

Ce projet a été réalisé par le Groupe S3-J composé de :

- BRENNE Gurvann
    + Stockage des informations
    + Généricité

- DEUDON Alexandre
    + Généricité
    + Robustesse

- HAZEBROUCK Antoine
    + Interface graphique

et l'apréciable participation de DHAYNAUT Lauriane 
qui as eu la chance de trouver une alternance ayant hélas entrainer son départ prématuré du projet

## Analyse des données :

#### Les distances :

Deux distances ont été implémenté :  
1. La distance de Manhattan  
<img src="https://wikimedia.org/api/rest_v1/media/math/render/svg/8254b03c522fdc4d30bf3f017d5c28903cf94a45">

2. La distance Euclidienne  
<img src="https://wikimedia.org/api/rest_v1/media/math/render/svg/6c1b62e93632085adf94b92ae47c481eab640516">

À l'usage nous avons pu constater que la plus efficace pour notre programme est la distance
Euclidienne car elle permet de mieux prendre en compte et de mettre en avant les écart entre chaque points.

#### La normalisation :

Nous l'avons implémenté en appliquant la formule suivante a chacune des distances calculées :  
```text
Valeur = (Valeur-ValeurMin)/(Valeur_ValeurMax-ValeurMin)
```

## Implémentation de k-NN :

#### Des débuts hasardeux :

Nous étions partis sur une utopie complétement générique, pour cela il nous fallait 3 choses :
- [x] Une classe java qui parviendrait à deviner le type des variables En lisant le csv
- [ ] générer une classe classifiable avec les attibuts correspondants à ces valeurs
- [x] Un classifieur générique

cela n'as malheureusement pas pu se faire a cause de deux problémes majeurs :
- Pour réaliser l'[intercession](https://fr.wikipedia.org/wiki/R%C3%A9flexion_(informatique) "intercession") nous avions choisis [ASM](https://asm.ow2.io/ "ASM"), mais le code binaire généré pendant l'execution n'étant pas suffisament rigoureux la JVM refuse de le combiner au code généré à la compilation.
- Le niveau de complexitée absolument absurde.

Nous nous sommes donc vite (peut étre pas assez) rendu compte que cela était très (TRES) compliqué et assez peu utile car nous n'avions que 3 utilisations différentes, nous nous sommes donc orientés vers une utilisation plus simple

#### Notre methode d'implémentation :

Une interface Classifiable qui permet à n'importe qui de créer une classe de choses à
classifier (Pokemons, Iris, Titanic par exemple) tout en garantissant au classifieur des méthodes
fournies et donc pouvoir faire un lien entre tout (Normaliseur, calcul de distance...)
Ainsi, c'est à la personne qui crée la classe de données de définir ce qu'il veut prendre en compte (ou non) dans le calcul des plus proches voisins (par une liste de colonnes).
Toutes les données sont transférées par le type Object. Les données en double sont 
stockées avec des colonnes et un booléen est présent pour savoir si la donnée qui va y 
être associée est drastique ou non (Par exemple, un nom est drastique, soit c'est le 
même, soit pas du tout, alors qu'un age ne l'est pas). C'est ainsi que nous pouvons faire la distinction entre Double et String dans le calcul de distance.

#### K-NN :

Pour ce qui est de la méthode des plus proches voisins en elle même, elle calcule pour tous les
éléments du classifieur la distance avec l'élément qu'on cherche à classifier et crée donc une
liste de DistanceElement (Un élément et la distance qui le sépare du point à classifier). La
classe DistanceElement est classifiable sur la distance, ce qui permet de trouver les k plus
proches voisins par un simple Collections.sort(). Nous étions initialement partis sur une idée de
HashMap<Element, Double> mais le tri des Map est une tâche relativement ardue et peu "Clean code"
On peut y choisir la méthode de calcul de distance, même si nous recommandons chaudement 
l'Euclidienne pour des raisons d'efficacitée.

## Robustesse :

Nous sommes fiers de vous présenter la robustesse de nos modèles

- Pokemon : 99%
- Iris : 94,17%
- Titanic : 79,55%

#### La méthode :

La méthode de robustesse est créée pour pouvoir sélectionner un pourcentage d’entraînement.
Illustrons ce point avec un exemple :
Si nous choisissons un pourcentage d'entraînement de 0,2 (20%), alors la méthode va créer
une liste d'éléments contenant 20% des éléments du classifieur dont les données sont issues,
et créera un deuxième classifieur qui lui ne contiendra que 80% des données du dernier. Ainsi
en exécutant la méthode de robustesse pour une liste d'éléments qui sera détaillée après, on
trouve le pourcentage de bonne réponse pour les 20 premiers pourcents, et ainsi de suite pour
autant de cycle qu'il faudra pour que toutes les données aient été testeur et testé.
Cette méthode nous évite d'avoir une robustesse de 0% si tous les éléments de classification
sont passés dans le même lot de test, car il n'y a pas qu'un seul lot de test. 

Ainsi nous obtenons une robustesse au mieux de ce que l'ont peut faire, et qui correspond à ce qu'on aurait
dans une situation réelle, où l'issue n'est pas connue à l'avance.

#### Robustesse sur un lot de données :
Cette méthode va, pour toutes les données, la classifier, vérifier sa classification, et si elle est
bonne, incrémenter une variable de bonnes réponses. Elle retournera le pourcentage par le
calcul de : Nombre de bonnes réponses / Taille du lot de test comme illustré ci-dessous :

```mermaid
graph LR
Z((Début)) --> A
A[classifier] --> B{Classification correcte ?}
B -- non --> C[Ne pas incrémenter]
B -- oui --> D[Incrémenter 'Bonnes réponses']
D --> E{reste t-il des données a traiter ?}
C --> E
E -- oui --> A
E -- non --> F((retourner pourcentage))
```
