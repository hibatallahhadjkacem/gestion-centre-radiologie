package IHM;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import Entities.Dossier;
import Entities.MedecinPrescripteur;

public class MedecinPrescripteurIHM {
	
	public static MedecinPrescripteur saisie() {
		Scanner sc=new Scanner(System.in);
		System.out.println("~ Medecin Prescripteur ~ ");
		int cin;
	    while (true) {
	        System.out.println("- CIN (8 chiffres) ~> ");
	        String cinInput = sc.nextLine();
	        if (cinInput.matches("\\d{8}")) { 
	            cin = Integer.parseInt(cinInput);
	            break;
	        } else {
	            System.out.println("Erreur : le CIN doit contenir exactement 8 chiffres. Veuillez réessayer.");
	        }
	    }

        String nom;
        while (true) {
            System.out.println("- Nom ~> ");
            nom = sc.nextLine().trim();
            if (nom.matches("[a-zA-Z ]+")) {
                break;
            } else {
                System.out.println("Erreur : Le nom doit contenir uniquement des lettres. Réessayez.");
            }
        }

        String prenom;
        while (true) {
            System.out.println("- Prenom ~> ");
            prenom = sc.nextLine().trim();
            if (prenom.matches("[a-zA-Z ]+")) {
                break;
            } else {
                System.out.println("Erreur : Le prénom doit contenir uniquement des lettres. Réessayez.");
            }
        }

	    String specialite;
	    while (true) {
	        System.out.println("- Spécialité ~> ");
	        specialite = sc.nextLine();
	        if (!specialite.trim().isEmpty()) {
	            break;
	        } else {
	            System.out.println("Erreur : la spécialité ne peut pas être vide. Veuillez réessayer.");
	        }
	    }

	    String tel;
	    while (true) {
	        System.out.println("- Numéro de téléphone (8 chiffres) ~> ");
	        tel = sc.nextLine();
	        if (tel.matches("\\d{8}")) {
	            break;
	        } else {
	            System.out.println("Erreur : le numéro de téléphone doit contenir exactement 8 chiffres. Veuillez réessayer.");
	        }
	    }

		return new MedecinPrescripteur(cin, nom, prenom, specialite, tel);

		
	}


	
	public static int saisieId() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- ID ~> ");
		int id=sc.nextInt();
		return id;
	}
	
	public static int saisieCIN() {
		Scanner sc=new Scanner(System.in);
		int cin;
	    while (true) {
	        System.out.println("- CIN (8 chiffres) ~> ");
	        String cinInput = sc.next();
	        if (cinInput.matches("\\d{8}")) { 
	            cin = Integer.parseInt(cinInput);
	            break;
	        } else {
	            System.out.println("Erreur : le CIN doit contenir exactement 8 chiffres. Veuillez réessayer.");
	        }
	    }
		return cin;
	}
	
	public static String saisieNom() {
		Scanner sc=new Scanner(System.in);
	       String nom;
	        while (true) {
	            System.out.println("- Nom ~> ");
	            nom = sc.nextLine().trim();
	            if (nom.matches("[a-zA-Z]+")) {
	                break;
	            } else {
	                System.out.println("Erreur : Le nom doit contenir uniquement des lettres. Réessayez.");
	            }
	        }
		return nom;
	}
	
	public static String saisiePrenom() {
		Scanner sc=new Scanner(System.in);
        String prenom;
        while (true) {
            System.out.println("- Prenom ~> ");
            prenom = sc.nextLine().trim();
            if (prenom.matches("[a-zA-Z]+")) {
                break;
            } else {
                System.out.println("Erreur : Le prénom doit contenir uniquement des lettres. Réessayez.");
            }
        }
		return prenom;
	}
	
	
	
	public static String saisieSpecialite() {
		Scanner sc=new Scanner(System.in);
	    String specialite;
	    while (true) {
	        System.out.println("- Spécialité ~> ");
	        specialite = sc.next();
	        if (!specialite.trim().isEmpty()) {
	            break;
	        } else {
	            System.out.println("Erreur : la spécialité ne peut pas être vide. Veuillez réessayer.");
	        }
	    }
		return specialite;
	}
	
	public static String saisieTel() {
		Scanner sc=new Scanner(System.in);
	    String tel;
	    while (true) {
	        System.out.println("- Numéro de téléphone (8 chiffres) ~> ");
	        tel = sc.next();
	        if (tel.matches("\\d{8}")) {
	            break;
	        } else {
	            System.out.println("Erreur : le numéro de téléphone doit contenir exactement 8 chiffres. Veuillez réessayer.");
	        }
	    }
		return tel;
	}
	



}
