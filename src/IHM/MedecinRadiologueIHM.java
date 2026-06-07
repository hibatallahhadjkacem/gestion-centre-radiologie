package IHM;

import java.util.Scanner;

import Entities.MedecinRadiologue;


public class MedecinRadiologueIHM {
	
	public static MedecinRadiologue saisie() {
		Scanner sc=new Scanner(System.in);
		System.out.println("~ Medecin Radiologue ~ ");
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

	    float salaire;
	    while (true) {
	        System.out.println("- Salaire (valeur positive) ~> ");
	        if (sc.hasNextFloat()) {
	            salaire = sc.nextFloat();
	            if (salaire > 0) {
	                break;
	            } else {
	                System.out.println("Erreur : le salaire doit être une valeur positive. Veuillez réessayer.");
	            }
	        } else {
	            System.out.println("Erreur : saisie invalide pour le salaire. Veuillez entrer un nombre.");
	            sc.next();
	        }
	    }
		System.out.println("- L'ID d'examen de ce Medecin ~> ");
		int idexamen=sc.nextInt();

		return new MedecinRadiologue(cin, nom, prenom, tel, salaire, idexamen);

		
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
	
	public static float saisieSalaire() {
		Scanner sc=new Scanner(System.in);
		float salaire;
	    while (true) {
	        System.out.println("- Salaire (valeur positive) ~> ");
	        if (sc.hasNextFloat()) {
	            salaire = sc.nextFloat();
	            if (salaire > 0) {
	                break;
	            } else {
	                System.out.println("Erreur : le salaire doit être une valeur positive. Veuillez réessayer.");
	            }
	        } else {
	            System.out.println("Erreur : saisie invalide pour le salaire. Veuillez entrer un nombre.");
	            sc.next();
	        }
	    }
		return salaire;
	}
	
	public static int saisieIdExamen() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- L'ID d'examen de ce Medecin ~> ");
		int idexamen=sc.nextInt();
		return idexamen;
	}

}
