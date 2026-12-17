# SAÉ 3.1 — Jalum, générateur de diagrammes de classes UML

Application Java qui affiche, modifie et exporte des diagrammes de classes UML
à partir d'un fichier XML. Elle comprend un `Controleur`, une couche **métier**,
une couche **xml** (lecture et écriture) et une couche **ihm** (Swing).

## Fonctionnalités

- Importer un fichier XML et afficher le diagramme
- Placer automatiquement les classes à l'import quand elles sont trop proches
- Déplacer les classes à la souris
- Modifier les classes, attributs, constructeurs et méthodes
- Enregistrer (ou enregistrer sous) au format XML
- Exporter le diagramme en PDF

## Arborescence du projet

```
Jalum/
├── .gitignore
├── CDC_XML2UML.pdf
└── src/
    ├── Controleur.java
    ├── ihm/
    │   ├── Frame.java
    │   ├── StyleOutils.java
    │   ├── composants/
    │   │   ├── BtnFleche.java
    │   │   ├── BtnSupprimer.java
    │   │   ├── ItemListeBtn.java
    │   │   ├── LblIconFleche.java
    │   │   ├── PanelTitre.java
    │   │   └── SectionDepliable.java
    │   ├── configuration/
    │   │   ├── GestionTag.java
    │   │   ├── PanelChampTags.java
    │   │   ├── PanelConfiguration.java
    │   │   ├── PanelInfo.java
    │   │   ├── PanelPresentation.java
    │   │   ├── PanelTag.java
    │   │   ├── PanelTags.java
    │   │   ├── choix/
    │   │   │   ├── PanelChoix.java
    │   │   │   └── PanelChoixVisibilite.java
    │   │   └── editeurs/
    │   │       ├── BtnMembreConfig.java
    │   │       ├── EditeurAttribut.java
    │   │       ├── EditeurConstanteEnum.java
    │   │       ├── EditeurConstructeur.java
    │   │       ├── EditeurMembre.java
    │   │       ├── EditeurMethode.java
    │   │       └── EditeurParametre.java
    │   ├── image/
    │   │   ├── icon_classe.png
    │   │   ├── icon_interface.png
    │   │   └── … (autres icônes .png)
    │   ├── information/
    │   │   ├── BtnClasse.java
    │   │   ├── BtnRelation.java
    │   │   ├── PanelArborescence.java
    │   │   ├── PanelInformation.java
    │   │   └── PanelRelations.java
    │   ├── menuBar/
    │   │   ├── BtnMenuBar.java
    │   │   └── PanelMenuBar.java
    │   └── vision/
    │       ├── Bloc.java
    │       ├── Compartiment.java
    │       ├── ConstantesVision.java
    │       ├── FabriqueBloc.java
    │       ├── GSouris.java
    │       ├── Liaison.java
    │       ├── PanelAttribut.java
    │       ├── PanelEnTete.java
    │       ├── PanelMethode.java
    │       ├── PanelVision.java
    │       ├── PlacementAuto.java
    │       └── Zone.java
    ├── metier/
    │   ├── Attribut.java
    │   ├── Classe.java
    │   ├── ConstanteEnum.java
    │   ├── Constructeur.java
    │   ├── MembreClasse.java
    │   ├── Methode.java
    │   ├── Portee.java
    │   ├── Projet.java
    │   ├── Relation.java
    │   ├── Variable.java
    │   └── Visibilite.java
    └── xml/
        ├── Code.dtd
        ├── Code.xml
        ├── EcritureXML.java
        └── LectureXML.java
```

## Placement automatique

À l'import, les positions du fichier XML sont conservées si toutes les classes
sont séparées d'au moins 40 px. Sinon, tout le diagramme est redisposé :

- les classes mères et les interfaces sont placées au-dessus des classes filles ;
- les classes liées (héritage, implémentation, type d'un attribut) sont regroupées ;
- la taille réelle de chaque bloc est prise en compte.

Les nouvelles positions ne sont écrites dans le XML qu'à l'enregistrement.
Les écarts se règlent dans `ConstantesVision` (`ECART_X`, `ECART_Y`, `ECART_MIN`).

## Récupérer le projet depuis GitHub

```bash
# Cloner le dépôt
git clone https://github.com/AdamPedersoli/Jalum.git

# Se placer dans le projet
cd Jalum

# S'assurer d'être sur la branche main
git checkout main

# Récupérer les dernières modifications
git pull origin main
```

## Prérequis

- **JDK** (`javac` et `java` disponibles dans le PATH)

```bash
java -version
javac -version
```

- **JDOM2** : télécharger le fichier `.jar` sur [jdom.org](http://www.jdom.org),
  puis le placer dans `Jalum/lib/` sous le nom `jdom2.jar` et l'ajouter au `CLASSPATH`

```bash
# Linux, depuis Jalum/
export CLASSPATH="$PWD/lib/jdom2.jar"
```

```bat
:: Windows, depuis Jalum\
set CLASSPATH=%CD%\lib\jdom2.jar
```

## Compiler et exécuter

Depuis le dossier `Jalum/` :

```bash
cd src
java Controleur.java
```

Cette commande compile et lance l'application. Elle demande **Java 22 ou plus
récent**, avec `jdom2.jar` présent dans le `CLASSPATH`.

## Format du fichier XML

Le fichier doit respecter la DTD `src/xml/Code.dtd`. Un exemple est fourni
dans `src/xml/Code.xml`. La DTD doit se trouver à côté du fichier importé
si celui-ci la référence avec `SYSTEM "Code.dtd"`.

## Générer la Javadoc

Depuis le dossier `Jalum/` (commandes Linux) :

```bash
# Liste des fichiers à documenter
find src -name "*.java" > compile.list

# Javadoc publique
javadoc -encoding UTF-8 -charset UTF-8 -cp lib/jdom2.jar -d doc @compile.list

# Javadoc complète (inclut les membres privés)
javadoc -private -encoding UTF-8 -charset UTF-8 -cp lib/jdom2.jar -d doc @compile.list
```

Ouvrir `doc/index.html` dans un navigateur pour la consulter.
