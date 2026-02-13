# Explication du template Acceleo (generateLDP.mtl)

## Fonctionnement général

Le template Acceleo prend en entrée un modèle XMI de type `Processus` et génère un fichier Java contenant une classe avec un `main`.

Le module est lié au méta-modèle LDP via son URI `http://LDP/1.0`, ce qui permet d'utiliser les types du méta-modèle (Processus, Activite, Action, etc.) dans le template.

## Partie 1 : séquence simple

Le template principal (`generateModelBaseS`) récupère la première activité via `debut.reference` et appelle `generateActiviteChain` qui parcourt la chaîne d'activités de manière récursive en suivant la référence `suivante`.

Pour chaque activité, on boucle sur ses actions et on appelle `generateAction`. Ce template utilise le polymorphisme d'Acceleo : il existe plusieurs versions de `generateAction` avec des types de paramètres différents (`InitVariable`, `InstantiationObjet`, `AppelMethode`). Acceleo choisit automatiquement la version la plus spécifique selon le type réel de l'action.

| Type d'action | Code Java généré |
|---|---|
| `InitVariable` avec valeur | `int n = 6;` |
| `InitVariable` sans valeur | `int resFact;` |
| `InstantiationObjet` | `Calcul calc = new Calcul();` |
| `AppelMethode` avec retour | `resFact = calc.factorial(n);` |
| `AppelMethode` sans retour | `log.printValue(resDiv);` |

## Partie 2 : séquences parallèles (fork/join)

Quand le parcours arrive sur une activité qui est l'`activiteEntrante` d'une Fourche, le template génère un `Thread` Java par branche parallèle. Les variables déclarées dans les branches sont générées comme champs `static` de la classe pour qu'elles restent accessibles après la jonction.

La Jonction génère un bloc `try { thread.join(); }` pour chaque thread, ce qui bloque le main jusqu'à la fin de toutes les branches. Ensuite, le parcours reprend normalement avec l'`activiteSortante` de la jonction.

## Concepts clés

1. **Récursion** sur `suivante` pour parcourir la séquence d'activités
2. **Polymorphisme de templates** : même nom `generateAction` mais types différents → Acceleo choisit automatiquement le bon template
3. **Threads Java** pour les branches parallèles, `join()` pour la synchronisation

```
generateModelBaseS(Processus)          <- point d'entrée
  └─ generateActiviteChain(init)       <- récursion
       ├─ generateAction(InitVariable)      <- polymorphisme
       ├─ generateAction(InstantiationObjet)
       ├─ FORK détecté
       │    ├─ Thread branche1 (generateBrancheParallele)
       │    └─ Thread branche2 (generateBrancheParallele)
       ├─ JOIN (thread.join())
       └─ generateActiviteChain(affichage)  <- suite après jonction
```
