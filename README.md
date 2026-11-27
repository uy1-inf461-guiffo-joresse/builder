# Patron Builder — INF461 (Devoir n° 4)

**Étudiant :** GUIFFO TATCHIM JORESSE — **Matricule :** 25G2037
**Formation :** Master 1 Professionnel SIGL — Université de Yaoundé I
**Enseignante :** Pr KIMBI XAVERIA

Ce dépôt contient le code source de l'exemple vu en cours et celui de l'exemple modifié pour le patron **Builder**.

## Contenu

| Package | Rôle |
|---|---|
| `src/cours/` | Exemple du cours : pizzas. `MonteurPizza` (monteur abstrait), `MonteurPizzaReine` / `MonteurPizzaPiquante` (monteurs concrets), `Pizza` (produit), `Directeur`, `Client` |
| `src/variante/` | Variante : billets de car. `MonteurBillet` (interface fluide), `MonteurBilletCar` (monteur concret avec validation et calcul du prix), `BilletCar` (produit immuable), `AgenceVoyage` (directeur), `Client` |
| `src/tests/` | `ValidationBuilderTest` : contrôles par assertions (cours, variante, validation) |
| `docs/` | Diagrammes de classes (PNG et SVG) |

## Compiler et exécuter

Depuis la racine du projet, avec un JDK :

```sh
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out cours.Client
java -cp out variante.Client
java -ea -cp out tests.ValidationBuilderTest
```

Sous PowerShell, lister les fichiers explicitement ou utiliser `Get-ChildItem -Recurse src -Filter *.java`.

## Remarque

Les tarifs de `MonteurBilletCar` sont des paramètres pédagogiques de simulation, et non les tarifs réels des agences de voyage.
