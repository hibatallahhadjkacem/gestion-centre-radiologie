package IHM;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import Entities.Categorie;
import Entities.Examen;


public class ExamenIHM {
	
	public static Examen saisie() {
		Scanner sc=new Scanner(System.in);
		System.out.println("~ Examen ~ ");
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
		String date;
	    while (true) {
	        System.out.println("- Date d'examen (format yyyy-MM-dd HH:MM) ~> ");
	        date = sc.nextLine();
	        try {
	            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
	            LocalDateTime.parse(date, formatter); 
	            break;
	        } catch (DateTimeParseException e) {
	            System.out.println("Erreur : veuillez entrer une date valide au format yyyy-MM-dd HH:mm.");
	        }
	    }

	    long dureeExamen;
	    while (true) {
	        System.out.println("- Durée d'examen (en minutes, doit être positive) ~> ");
	        try {
	            dureeExamen = sc.nextLong();
	            if (dureeExamen > 0) {
	                break;
	            } else {
	                System.out.println("Erreur : la durée doit être un nombre positif.");
	            }
	        } catch (Exception e) {
	            System.out.println("Erreur : veuillez entrer une durée valide.");
	            sc.next(); 
	        }
	    }

		
		System.out.println("- Id Rendez-Vous de ce Examen ~> ");
		int idRendezVous=sc.nextInt();
		return new Examen(examen, date, dureeExamen, idRendezVous);

		
	}
	
	
	public static int saisieId() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- ID ~> ");
		int id=sc.nextInt();
		return id;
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
	
	
	public static String saisieDate() {
		Scanner sc=new Scanner(System.in);
		String date;
	    while (true) {
	        System.out.println("- Date d'examen (format yyyy-MM-dd HH:MM) ~> ");
	        date = sc.nextLine();
	        try {
	            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
	            LocalDateTime.parse(date, formatter); 
	            break;
	        } catch (DateTimeParseException e) {
	            System.out.println("Erreur : veuillez entrer une date valide au format yyyy-MM-dd HH:mm.");
	        }
	    }
		return date;
	}
	
	public static int saisieidSalleExamen() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- La salle d'examen de cet examen  ~> ");
		int idSalleExamen=sc.nextInt();
		return idSalleExamen;
	}
	
	public static long saisiedureeExamen() {
		Scanner sc=new Scanner(System.in);
	    long dureeExamen;
	    while (true) {
	        System.out.println("- Durée d'examen (en minutes, doit être positive) ~> ");
	        try {
	            dureeExamen = sc.nextLong();
	            if (dureeExamen > 0) {
	                break;
	            } else {
	                System.out.println("Erreur : la durée doit être un nombre positif.");
	            }
	        } catch (Exception e) {
	            System.out.println("Erreur : veuillez entrer une durée valide.");
	            sc.next(); 
	        }
	    }
		return dureeExamen;
	}
	
	public static int saisieidRendezVous() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- Id Rendez-Vous de ce Examen ~> ");
		int idRendezVous=sc.nextInt();
		return idRendezVous;
	}


}
