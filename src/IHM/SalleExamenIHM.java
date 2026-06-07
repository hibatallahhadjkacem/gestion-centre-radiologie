package IHM;

import java.util.Scanner;

import Entities.Categorie;
import Entities.SalleExamen;


public class SalleExamenIHM {
	public static SalleExamen saisie() {
		Scanner sc=new Scanner(System.in);
		System.out.println("~ Salle Examen ~ ");
		System.out.println("- Nom du salle ~> ");
		String nom=sc.nextLine();
		
		System.out.println("~ Veuillez choisir une option en saisissant le numéro correspondant : ~");
		System.out.println("1 ~> Radiographie");
		System.out.println("2 ~> Echographie ");
		System.out.println("3 ~> Mammographie ");
		System.out.println("4 ~> Doppler");
		System.out.println("5 ~> Scanner ");
		System.out.println("6 ~> IRM  ");
		int choix;
		do {
		System.out.println("~ Votre choix ( entre 1 et 6 ) ~");
		System.out.print("- L'examen de ce rendez-vous ~> ");
		choix=sc.nextInt();
		}while (choix<1 ||choix>6);
		
		 
		Categorie examen = null;
		switch(choix) {
		case 1:
			examen = Categorie.Radiographie;
			break;
		case 2:
			examen =Categorie.Echographie;
			break;
		case 3:
			examen =Categorie.Mammographie;
			break;
		case 4:
			examen =Categorie.Doppler;
			break;
		case 5:
			examen =Categorie.Scanner;
			break;
		case 6:
			examen =Categorie.IRM;
			break;
		
		}


		return new SalleExamen(nom, examen);
		
	}


	public static int saisieId() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- ID ~> ");
		int id=sc.nextInt();
		return id;
	}
	
	public static String saisieNomSalle() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- Nom de salle ~> ");
		String nom=sc.next();
		return nom;
	}
	
	public static Categorie saisieExamen() {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("~ Veuillez choisir une option en saisissant le numéro correspondant : ~");
		System.out.println("1 ~> Radiographie");
		System.out.println("2 ~> Echographie ");
		System.out.println("3 ~> Mammographie ");
		System.out.println("4 ~> Doppler");
		System.out.println("5 ~> Scanner ");
		System.out.println("6 ~> IRM  ");
		int choix;
		do {
		System.out.println("~ Votre choix ( entre 1 et 6 ) ~");
		System.out.print("- L'examen de ce rendez-vous ~> ");
		choix=sc.nextInt();
		}while (choix<1 ||choix>6);
		
		 
		Categorie examen = null;
		switch(choix) {
		case 1:
			examen = Categorie.Radiographie;
			break;
		case 2:
			examen =Categorie.Echographie;
			break;
		case 3:
			examen =Categorie.Mammographie;
			break;
		case 4:
			examen =Categorie.Doppler;
			break;
		case 5:
			examen =Categorie.Scanner;
			break;
		case 6:
			examen =Categorie.IRM;
			break;
		
		}
		return examen;
	}


	

}
