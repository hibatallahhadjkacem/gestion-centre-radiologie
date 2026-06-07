package IHM;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import Entities.Categorie;
import Entities.RendezVous;

public class RendezVousIHM {
	

	public static RendezVous saisie() {
		Scanner sc=new Scanner(System.in);
		System.out.println("~ Rendez-vous ~ ");
        String dateStr;
        while (true) {
            System.out.println("- Date de rendez-vous (format yyyy-MM-dd HH:mm) ~> ");
            dateStr = sc.nextLine().trim();
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                LocalDateTime.parse(dateStr, formatter); 
                break; 
            } catch (DateTimeParseException e) {
                System.out.println("Erreur : Date invalide. Assurez-vous qu'elle respecte le format yyyy-MM-dd HH:mm. Réessayez.");
            }
        }
		System.out.println("- Le patient de ce rendez-vous ~> ");
		int idPatient=sc.nextInt();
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
		
		return new RendezVous(dateStr, idPatient, examen);

		
	}

	
	public static int saisieId() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- ID ~> ");
		int id=sc.nextInt();
		return id;
	}
	
	public static String saisieDate() {
		Scanner sc=new Scanner(System.in);
        String dateStr;
        while (true) {
            System.out.println("- Date de rendez-vous (format yyyy-MM-dd HH:mm) ~> ");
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
	
	public static int saisieidPatient() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- Le patient de ce rendez-vous ~> ");
		int idPatient=sc.nextInt();
		return idPatient;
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
