package IHM;

import java.util.Scanner;

import Affichage.RelationEntreControleur;

public class IHMMENU {
////////
	public static int aff(String message) {
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("~ Veuillez choisir une option en saisissant le numéro correspondant : ~");
		System.out.println("1 ~> Ajouter un"+message);
		System.out.println("2 ~> Suprimer un"+message);
		System.out.println("3 ~> Modifier un"+message);
		System.out.println("4 ~> Afficher un"+message);
		System.out.println("5 ~> Suprimer tous les"+message);
		System.out.println("6 ~> Afficher tous les"+message);
		System.out.println("7 ~> Quitter ");
		Scanner sc=new Scanner(System.in);
		int choix;
		do {
		System.out.println("~ Votre choix ( entre 1 et 7 ) ~");
		System.out.print("~> ");
		choix=sc.nextInt();
		}while (choix<1 ||choix>7);
		return choix;
	};
	///////
	
	//////
	public static int aff() {
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("~ Veuillez choisir une option en saisissant le numéro correspondant : ~");
		System.out.println("1 ~> Patient ");
		System.out.println("2 ~> Medecin Prescripteur ");
		System.out.println("3 ~> Medecin Radiologue ");
		System.out.println("4 ~> Technicien");
		System.out.println("5 ~> Rendez-vous ");
		System.out.println("6 ~> Dossier ");
		System.out.println("7 ~> Compte-rendu ");
		System.out.println("8 ~> Examen ");
		System.out.println("9 ~> Salle Examen ");
		System.out.println("10 ~> Depense ");
		System.out.println("11 ~> Revenu ");
		System.out.println("12 ~> Affiche l'aspects financiers");
		System.out.println("13 ~> Quitter");
		Scanner sc=new Scanner(System.in);
		int choix;
		do {
		System.out.println("~ Votre choix ( entre 1 et 13 ) ~");
		System.out.print("~> ");
		choix=sc.nextInt();
		}while (choix<1 ||choix>13);
		
		return choix;
	}
	////////
	
	///////
	public static int menuUpdate() {
		
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("~ Qu'est-ce que tu veux modifier ?  ~");
		System.out.println("1 ~> CIN");
		System.out.println("2 ~> Nom");
		System.out.println("3 ~> Prenom");
		System.out.println("4 ~> Date de naissance");
		System.out.println("5 ~> Adresse");
		System.out.println("6 ~> Numero de telephone");
		System.out.println("7 ~> Quitter ");
		Scanner sc=new Scanner(System.in);
		int choix;
		do {
		System.out.println("~ Votre choix ( entre 1 et 7 ) ~");
		System.out.print("~> ");
		choix=sc.nextInt();
		}while (choix<1 ||choix>7);
		return choix;
		
		
	}
	
	public static int menuUpdateDossier() {
		
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("~ Qu'est-ce que tu veux modifier ?  ~");
		System.out.println("1 ~> Ordonnance");
		System.out.println("2 ~> ID Patient");
		System.out.println("3 ~> ID Medecin");
		System.out.println("4 ~> Quitter ");
		Scanner sc=new Scanner(System.in);
		int choix;
		do {
		System.out.println("~ Votre choix ( entre 1 et 4 ) ~");
		System.out.print("~> ");
		choix=sc.nextInt();
		}while (choix<1 ||choix>4);
		return choix;
		
		
	}
	
	public static int menuUpdatemed() {
		
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("~ Qu'est-ce que tu veux modifier ?  ~");
		System.out.println("1 ~> CIN");
		System.out.println("2 ~> Nom");
		System.out.println("3 ~> Prenom");
		System.out.println("4 ~> Numero de telephone");
		System.out.println("5 ~> specialite");
		System.out.println("6 ~> Quitter ");
		Scanner sc=new Scanner(System.in);
		int choix;
		do {
		System.out.println("~ Votre choix ( entre 1 et 6 ) ~");
		System.out.print("~> ");
		choix=sc.nextInt();
		}while (choix<1 ||choix>6);
		return choix;
		
		
	}
	
	public static int menuUpdaterend() {
		
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("~ Qu'est-ce que tu veux modifier ?  ~");
		System.out.println("1 ~> Date de rendez-vous");
		System.out.println("2 ~> ID Patient");
		System.out.println("3 ~> Type d'Examen");
		System.out.println("4 ~> Quitter ");
		Scanner sc=new Scanner(System.in);
		int choix;
		do {
		System.out.println("~ Votre choix ( entre 1 et 4 ) ~");
		System.out.print("~> ");
		choix=sc.nextInt();
		}while (choix<1 ||choix>4);
		return choix;
		
		
	}
	
	public static int menuUpdateCompteRendu() {
		
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("~ Qu'est-ce que tu veux modifier ?  ~");
		System.out.println("1 ~> Resultat");
		System.out.println("2 ~> Date de compte-rendu");
		System.out.println("3 ~> ID Medecin");
		System.out.println("4 ~> ID Patient");
		System.out.println("5 ~> Quitter ");
		Scanner sc=new Scanner(System.in);
		int choix;
		do {
		System.out.println("~ Votre choix ( entre 1 et 5 ) ~");
		System.out.print("~> ");
		choix=sc.nextInt();
		}while (choix<1 ||choix>5);
		return choix;
		
		
	}
	
	public static int menuUpdateMedecinRadiologue() {
		
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("~ Qu'est-ce que tu veux modifier ?  ~");
		System.out.println("1 ~> CIN");
		System.out.println("2 ~> Nom");
		System.out.println("3 ~> Prenom");
		System.out.println("4 ~> Numero de telephone");
		System.out.println("5 ~> Salaire");
		System.out.println("6 ~> Quitter ");
		Scanner sc=new Scanner(System.in);
		int choix;
		do {
		System.out.println("~ Votre choix ( entre 1 et 6 ) ~");
		System.out.print("~> ");
		choix=sc.nextInt();
		}while (choix<1 ||choix>6);
		return choix;
		
		
	}
	
	public static int menuUpdatetech() {
		
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("~ Qu'est-ce que tu veux modifier ?  ~");
		System.out.println("1 ~> CIN");
		System.out.println("2 ~> Nom");
		System.out.println("3 ~> Prenom");
		System.out.println("4 ~> Numero de telephone");
		System.out.println("5 ~> Salaire");
		System.out.println("6 ~> Competence");
		System.out.println("7 ~> Quitter ");
		Scanner sc=new Scanner(System.in);
		int choix;
		do {
		System.out.println("~ Votre choix ( entre 1 et 7 ) ~");
		System.out.print("~> ");
		choix=sc.nextInt();
		}while (choix<1 ||choix>7);
		return choix;
		
		
	}
	
	public static int menuUpdateSalleExamen() {
		
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("~ Qu'est-ce que tu veux modifier ?  ~");
		System.out.println("1 ~> Nom du salle");
		System.out.println("2 ~> Type d'examen pour cette salle ");
		System.out.println("3 ~> Quitter ");
		Scanner sc=new Scanner(System.in);
		int choix;
		do {
		System.out.println("~ Votre choix ( entre 1 et 3 ) ~");
		System.out.print("~> ");
		choix=sc.nextInt();
		}while (choix<1 ||choix>3);
		return choix;
		
		
	}
	
	
	public static int menuUpdateRev() {
		
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("~ Qu'est-ce que tu veux modifier ?  ~");
		System.out.println("1 ~> Montant");
		System.out.println("2 ~> Date de revenu");
		System.out.println("3 ~> Source");
		System.out.println("4 ~> Quitter ");
		Scanner sc=new Scanner(System.in);
		int choix;
		do {
		System.out.println("~ Votre choix ( entre 1 et 4 ) ~");
		System.out.print("~> ");
		choix=sc.nextInt();
		}while (choix<1 ||choix>4);
		return choix;
		}
		
	
		public static int menuUpdateDep() {
			
			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
			System.out.println("~ Qu'est-ce que tu veux modifier ?  ~");
			System.out.println("1 ~> Montant");
			System.out.println("2 ~> Date de revenu");
			System.out.println("3 ~> Description");
			System.out.println("4 ~> Quitter ");
			Scanner sc=new Scanner(System.in);
			int choix;
			do {
			System.out.println("~ Votre choix ( entre 1 et 4 ) ~");
			System.out.print("~> ");
			choix=sc.nextInt();
			}while (choix<1 ||choix>4);
			return choix;
		
	}
		
		public static int menuUpdateExamen() {
			
			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
			System.out.println("~ Qu'est-ce que tu veux modifier ?  ~");
			System.out.println("1 ~> Categorie");
			System.out.println("2 ~> Date d'examen");
			System.out.println("3 ~> ID Salle Examen");
			System.out.println("4 ~> Duree d'examen");
			System.out.println("5 ~> Quitter ");
			Scanner sc=new Scanner(System.in);
			int choix;
			do {
			System.out.println("~ Votre choix ( entre 1 et 6 ) ~");
			System.out.print("~> ");
			choix=sc.nextInt();
			}while (choix<1 ||choix>6);
			return choix;
			
			
		}
	
	/////
	
	public static void progPrincipal() {
		int choix;
		do {
			choix=IHMMENU.aff();
			RelationEntreControleur.prog(choix);
			
		}while(choix<13);
		
		System.out.println("** bye **");
		
	}

}
