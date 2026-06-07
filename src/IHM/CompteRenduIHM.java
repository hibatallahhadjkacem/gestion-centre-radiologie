package IHM;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import Entities.CompteRendu;



public class CompteRenduIHM {
	public static CompteRendu saisie() {
		Scanner sc=new Scanner(System.in);
		System.out.println("~ Compte-rendu ~ ");
	    String resultat;
		while (true) {
    		System.out.println("- Resultat ~> ");
    		resultat = sc.nextLine();
	        
	        if (resultat.isEmpty()) {
	            System.out.println("Erreur : La description ne peut pas être vide. Veuillez entrer une description.");
	        } else {
	            break;  
	        }
	    }
 

		
	    String date;
	    while (true) {
			System.out.println("- Date de compte-rendu ( format yyyy-MM-dd ) ~> ");
			date = sc.nextLine();
	        try {
	            LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
	            break;
	        } catch (DateTimeParseException e) {
	            System.out.println("Erreur : la date doit être au format yyyy-MM-dd. Veuillez réessayer.");
	        }
	    }
		System.out.println("- L'ID du Medecin de ce compte-rendu ~> ");
		int idMedecin=sc.nextInt();
		System.out.println("- L'ID du Patient de ce compte-rendu ~> ");
		int idPatient=sc.nextInt();
		
		return new CompteRendu(resultat, date, idMedecin, idPatient);

		
	}

	
	public static int saisieId() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- ID ~> ");
		int id=sc.nextInt();
		return id;
	}
	
	
	public static String saisieResultat() {
		Scanner sc=new Scanner(System.in);
	    String resultat;
		while (true) {
    		System.out.println("- Resultat ~> ");
    		resultat = sc.nextLine();
	        
	        if (resultat.isEmpty()) {
	            System.out.println("Erreur : La description ne peut pas être vide. Veuillez entrer une description.");
	        } else {
	            break;  
	        }
	    }
		return resultat;
	}
	
	public static String saisieDate() {
		Scanner sc=new Scanner(System.in);
	    String date;
	    while (true) {
			System.out.println("- Date de compte-rendu ( format yyyy-MM-dd ) ~> ");
			date = sc.next();
	        try {
	            LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
	            break;
	        } catch (DateTimeParseException e) {
	            System.out.println("Erreur : la date doit être au format yyyy-MM-dd. Veuillez réessayer.");
	        }
	    }
		return date;
	}
	
	public static int saisieidMedecin() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- L'ID du Medecin de ce dossier ~> ");
		int idMedecin=sc.nextInt();
		return idMedecin;
	}
	
	public static int saisieidPatient() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- L'ID du Patient de ce compte-rendu ~> ");
		int idPatient=sc.nextInt();
		return idPatient;
	}
	
	
	
	



}
