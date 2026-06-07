#  Gestion d'un Centre de Radiologie
![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![JSON](https://img.shields.io/badge/JSON-000000?style=for-the-badge&logo=json&logoColor=white)
![Eclipse](https://img.shields.io/badge/Eclipse-2C2255?style=for-the-badge&logo=eclipse&logoColor=white)

##  Description
Application Java de gestion d'un centre de radiologie développée dans le cadre 
d'un Mini-Projet académique à la Faculté des Sciences de Bizerte, 
Université de Carthage (CPI2 - 2024).

##  Fonctionnalités
-  Paramétrage des informations du centre
-  Gestion des dossiers patients
-  Gestion des médecins prescripteurs
-  Gestion des examens de radiologie (Scanner, IRM, Échographie...)
-  Gestion des salles d'examen
-  Gestion des médecins radiologues et techniciens
-  Gestion des rendez-vous
-  Gestion des comptes rendus
-  Gestion des dépenses et revenus

##  Technologies utilisées
- Java (Eclipse IDE)
- JSON (persistance des données)
- Architecture en couches (MVC)
- Interface console

##  Structure du projet
```
src/
├── Entities/      # Classes métier (Patient, Médecin, Examen...)
├── Repositories/  # Accès et persistance des données JSON
├── Service/       # Logique métier
├── Controleur/    # Coordination entre couches
├── IHM/           # Interface utilisateur console
└── Affichage/     # Affichage des menus et résultats
```

##  Comment lancer le projet
1. Cloner le repository
```bash
git clone https://github.com/hibatallah-hadjkacem/gestion-centre-radiologie
```
2. Ouvrir avec Eclipse IDE
3. Vérifier que la bibliothèque JSON est bien importée
4. Lancer `Main.java`

##  Réalisé par
- Hibat Allah Hadj Kacem

##  Contexte académique
- **Établissement** : Faculté des Sciences de Bizerte, Université de Carthage
- **Classe** : CPI2
- **Matière** : Mini Projet Java
- **Année** : 2024
