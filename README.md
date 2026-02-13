# Projet PG-IDM : Génération de code Java avec Acceleo

## Description

Ce projet implémente un générateur de code Java à partir de modèles de processus définis avec le DSL LDP (Langage de Définition de Processus). Le méta-modèle est défini en Ecore et la génération de code se fait avec Acceleo.

## Structure du projet

- `Projet/` : projet EMF contenant le méta-modèle et les modèles
  - `metamodels/LDP.ecore` : le méta-modèle Ecore
  - `models/calcul.xmi` : modèle de processus séquentiel (partie 1)
  - `models/calcul_parallel.xmi` : modèle avec séquences parallèles (partie 2)
  - `src/generate/` : code Java généré + classes utilitaires (Calcul.java, Logger.java)
- `acceleo.LDP/` : projet Acceleo contenant le template de génération
  - `src/acceleo/LDP/main/generateLDP.mtl` : template Acceleo

## Méta-modèle

Le méta-modèle LDP contient les classes suivantes :

- `Processus` : élément racine, contient les activités, le début, la fin, les fourches et les jonctions
- `Activite` : une étape du processus, contient des actions, liens suivante/précédente
- `Debut` / `Fin` : pseudo-états de début et fin du processus
- `Action` (abstraite) : classe de base pour les actions
- `InitVariable` : déclaration d'une variable primitive
- `InstantiationObjet` : instanciation d'un objet
- `AppelMethode` : appel de méthode sur un objet
- `Variable` : représente une variable
- `Fourche` : point de séparation en séquences parallèles
- `Jonction` : point de synchronisation des séquences parallèles

## Fonctionnalités implémentées

### Partie 1 : séquence simple

- Génération d'une classe Java avec un `main` à partir d'un processus séquentiel
- Gestion des trois types d'actions : initialisation de variable, instanciation d'objet, appel de méthode
- Parcours récursif de la chaîne d'activités via la référence `suivante`

### Partie 2 : séquences parallèles

- Ajout des concepts de fourche et jonction dans le méta-modèle
- Génération de threads Java pour les branches parallèles
- Synchronisation avec `thread.join()` au niveau de la jonction
- Les variables des branches parallèles sont déclarées en `static` pour être accessibles après la jonction

## Exécution

Deux configurations de Run sont prévues (Run As > Launch Acceleo Application) :

### Configuration 1 : séquence simple (GenerateLDP)

| Champ | Valeur |
|---|---|
| Project | `acceleo.LDP` |
| Main class | `acceleo.LDP.main.GenerateLDP` |
| Model | `/Projet/models/calcul.xmi` |
| Target | `/Projet/src/generate` |

Cette configuration génère le fichier `initProcess.java` avec une séquence simple d'activités.

### Configuration 2 : séquences parallèles (New_configuration)

| Champ | Valeur |
|---|---|
| Project | `acceleo.LDP` |
| Main class | `acceleo.LDP.main.GenerateLDP` |
| Model | `/Projet/models/calcul_parallel.xmi` |
| Target | `/Projet/src/generate` |

Cette configuration génère le fichier `initProcess.java` avec des threads Java pour les branches parallèles.

## Ce qui fonctionne

- Génération de code à partir de `calcul.xmi` (séquence simple)
- Génération de code à partir de `calcul_parallel.xmi` (séquences parallèles avec threads)
- Les deux fichiers générés compilent et s'exécutent correctement
