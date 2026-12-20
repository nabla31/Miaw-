# MIAW+ Android

Premier socle Android de MIAW+, basé sur les captures MIAW.tv fournies.

## État
- Kotlin + Jetpack Compose
- Thème sombre et accent vert citron
- Accueil inspiré des captures
- Navigation inférieure : Accueil, Recherche, Téléchargements, Profil
- Workflow GitHub Actions pour compiler un APK debug

Les affiches et contenus sont provisoires. Aucune API MIAW n'est supposée ni intégrée. Recherche, Téléchargements et Profil sont des premières structures, pas encore des fonctions terminées.

## Compilation
Chaque push sur main et chaque lancement manuel du workflow compile l'APK avec Java 17 et Gradle 8.9.
Artefact GitHub Actions : MIAW-plus-debug-apk
