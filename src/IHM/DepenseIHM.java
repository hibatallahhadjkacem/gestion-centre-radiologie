package IHM;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import Entities.Depense;


public class DepenseIHM {
	
	public static Depense saisie() {
		Scanner sc=new Scanner(System.in);
		System.out.println("~ Depense ~ ");
		
		float montant;
        while (true) {
            System.out.println("- Montant (nombre positif) ~> ");
            try {
                montant = Float.parseFloat(sc.nextLine().trim());
                if (montant > 0) {
                    break;
                } else {
                    System.out.println("Erreur : Le montant doit être un nombre positif. Réessayez.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erreur : Veuillez entrer un nombre valide pour le montant. Réessayez.");
            }
        }


        String description;
        while (true) {
        	System.out.println("- Description (sans chiffres) ~> ");
        	description = sc.nextLine().trim();
            if (description.matches("[a-zA-Z\\s]+")) { 
                break;
            } else {
                System.out.println("Erreur : La source ne doit contenir que des lettres et des espaces. Réessayez.");
            }
        }

        
        String dateStr;
        while (true) {
            System.out.println("- Date de revenu (format yyyy-MM-dd HH:mm) ~> ");
            dateStr = sc.nextLine().trim();
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                LocalDateTime.parse(dateStr, formatter);
                break; 
            } catch (DateTimeParseException e) {
                System.out.println("Erreur : Date invalide. Assurez-vous qu'elle respecte le format yyyy-MM-dd HH:mm. Réessayez.");
            }
        }

		return new Depense(montant, description, dateStr);

		
	}

	
	public static int saisieId() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- ID ~> ");
		int id=sc.nextInt();
		return id;
	}
	
	public static float saisieMontant() {
		Scanner sc=new Scanner(System.in);
		float montant;
        while (true) {
            System.out.println("- Montant (nombre positif) ~> ");
            try {
                montant = Float.parseFloat(sc.nextLine().trim());
                if (montant > 0) {
                    break;
                } else {
                    System.out.println("Erreur : Le montant doit être un nombre positif. Réessayez.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erreur : Veuillez entrer un nombre valide pour le montant. Réessayez.");
            }
        }
		return montant;
	}
	
	public static String saisieDescription() {
		Scanner sc=new Scanner(System.in);
        String description;
        while (true) {
        	System.out.println("- Description (sans chiffres) ~> ");
        	description = sc.nextLine().trim();
            if (description.matches("[a-zA-Z\\s]+")) { 
                break;
            } else {
                System.out.println("Erreur : La source ne doit contenir que des lettres et des espaces. Réessayez.");
            }
        }
		return description;
	}
	
	public static String saisieDate() {
		Scanner sc=new Scanner(System.in);
        String dateStr;
        while (true) {
            System.out.println("- Date de revenu (format yyyy-MM-dd HH:mm) ~> ");
            dateStr = sc.nextLine().trim();
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                LocalDateTime.parse(dateStr, formatter);
                break; 
            } catch (DateTimeParseException e) {
                System.out.println("Erreur : Date invalide. Assurez-vous qu'elle respecte le format yyyy-MM-dd HH:mm. Réessayez.");
            }
        }
		return dateStr;
	}
	

}
