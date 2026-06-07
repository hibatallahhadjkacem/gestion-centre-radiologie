package IHM;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import Entities.Dossier;
import Entities.Patient;
import Entities.RendezVous;

public class PatientIHM {
	
	
	public static Patient saisie() {
		Scanner sc=new Scanner(System.in);
		System.out.println("~ Patient ~ ");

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

	    
	    String dateNaissance;
	    while (true) {
	        System.out.println("- Date de naissance (format yyyy-MM-dd) ~> ");
	        dateNaissance = sc.next();
	        try {
	            LocalDate.parse(dateNaissance, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
	            break;
	        } catch (DateTimeParseException e) {
	            System.out.println("Erreur : la date doit être au format yyyy-MM-dd. Veuillez réessayer.");
	        }
	    }

	    
	    System.out.println("- Adresse ~> ");
	    sc.nextLine(); 
	    String adresse = sc.nextLine();

	    
	    String tel;
	    while (true) {
	        System.out.println("- Numéro de téléphone (8 chiffres) ~> ");
	        tel = sc.nextLine();
	        if (tel.matches("\\d{8}")) { // Vérifie que l'entrée est exactement 8 chiffres.
	            break;
	        } else {
	            System.out.println("Erreur : le numéro de téléphone doit contenir exactement 8 chiffres. Veuillez réessayer.");
	        }
	    }
	
		return new Patient(cin, nom, prenom, dateNaissance, adresse, tel);
		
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
	

	
	public static String saisieDate() {
		Scanner sc=new Scanner(System.in);
	    String dateNaissance;
	    while (true) {
	        System.out.println("- Date de naissance (format yyyy-MM-dd) ~> ");
	        dateNaissance = sc.next();
	        try {
	            LocalDate.parse(dateNaissance, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
	            break;
	        } catch (DateTimeParseException e) {
	            System.out.println("Erreur : la date doit être au format yyyy-MM-dd. Veuillez réessayer.");
	        }
	    }
		return dateNaissance;
	}
	
	public static String saisieAdresse() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- Adresse ~> ");
		String adresse=sc.next();
		return adresse;
	}
	
	public static String saisieTel() {
		Scanner sc=new Scanner(System.in);
	    String tel;
	    while (true) {
	        System.out.println("- Numéro de téléphone (8 chiffres) ~> ");
	        tel = sc.next();
	        if (tel.matches("\\d{8}")) { // Vérifie que l'entrée est exactement 8 chiffres.
	            break;
	        } else {
	            System.out.println("Erreur : le numéro de téléphone doit contenir exactement 8 chiffres. Veuillez réessayer.");
	        }
	    }
		return tel;
	}
	

}
