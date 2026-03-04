# 🌦️ Météo Express

Météo Express est une application Android moderne, rapide et élégante permettant de consulter les prévisions météorologiques de n'importe quelle ville dans le monde en temps réel. Développée en Java, l'application offre une interface utilisateur intuitive basée sur les principes du **Material Design 3**.

---

## 📱 Aperçu des Fonctionnalités

* **Recherche Globale** : Saisissez le nom de la ville de votre choix pour obtenir ses données météorologiques instantanément.
* **Prévisions Détaillées** : Affichage clair des températures (min/max), de la pression atmosphérique et du taux d'humidité.
* **Interface Moderne (Material You)** : Utilisation de cartes avec ombres portées, coins arrondis, et intégration parfaite aux écrans récents (Edge-to-Edge).
* **Icônes Dynamiques** : Les icônes s'adaptent automatiquement en fonction du temps (Soleil, Pluie, Nuages, etc.).

---

## 🛠️ Technologies & Outils Utilisés

* **Langage de programmation** : Java
* **UI/UX** : XML, Material Components for Android (Material 3)
* **Requêtes Réseau** : [Volley](https://google.github.io/volley/) pour l'appel asynchrone aux API Web.
* **API Météo** : Intégration de l'interface REST d'OpenWeatherMap (`api.openweathermap.org`).
* **Format de Données** : Parsing de réponses complexes au format JSON.
* **SDK Android** : Ciblage de l'API 36 avec rétrocompatibilité jusqu'à l'API 31.

---

## 🚀 Installation & Exécution

Pour compiler et lancer cette application sur votre machine, suivez ces étapes :

1. **Cloner le dépôt** (ou ouvrir le dossier du projet) :
   ```bash
   git clone https://github.com/votre-nom/meteo-express.git
   ```
2. **Ouvrir avec Android Studio** :
   * Lancez Android Studio.
   * Cliquez sur `File` > `Open` et sélectionnez le dossier `Meto`.
3. **Synchroniser Gradle** :
   Android Studio va automatiquement télécharger les dépendances nécessaires (comme la bibliothèque Volley).
4. **Lancer l'application** :
   * Branchez votre appareil Android (avec le débogage USB activé) ou lancez un émulateur.
   * Cliquez sur le bouton "Run" (▶️) en haut de l'écran ou appuyez sur `Shift + F10`.

---

## 📁 Architecture du Projet (Aperçu)

Le code source est organisé simplement selon le modèle MVC (Modèle-Vue-Contrôleur) basique adapté à Android :

* `MainActivity.java` : Le contrôleur principal gérant la barre de recherche, la connexion à l'API via Volley et l'initialisation de la liste.
* `MeteoListModel.java` / `MeteoItem.java` : Le modèle de données et l'adapteur personnalisé (`ArrayAdapter`) responsable de lier les données météo à l'interface visuelle.
* `activity_main.xml` : La structure principale de la vue, gérant l'AppBar et le ListView immersif.
* `list_item_layout.xml` : Le design spécifique de chaque "carte" de prévision météo générée dans la liste.

---

## 🔑 Note sur la Clé API

L'application utilise l'API d'OpenWeatherMap pour récupérer ses données. 
*Note pour les développeurs* : Une clé API de démonstration ou intégrée est présente dans le code. Pour une utilisation intensive en production, il est recommandé de générer votre propre clé API gratuite sur [openweathermap.org](https://openweathermap.org/) et de la remplacer dans la variable `url` au sein de `MainActivity.java`.

---

## 🤝 Contribution

Les contributions, les problèmes (issues) et les demandes de fusion (pull requests) sont les bienvenues !
Si vous avez des idées pour améliorer le design ou ajouter de nouvelles fonctionnalités (comme la géolocalisation automatique), n'hésitez pas.

---
*Ce projet est réalisé dans un but éducatif et de démonstration technique du développement Android natif en Java.*
