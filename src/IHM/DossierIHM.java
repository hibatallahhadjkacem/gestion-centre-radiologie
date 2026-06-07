package IHM;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import Entities.Dossier;

public class DossierIHM {
	
	public static Dossier saisie() {
		Scanner sc=new Scanner(System.in);
		System.out.println("~ Dossier ~ ");
	    String ordonnance;
	    while (true) {
	        System.out.println("- Ordonnance ~> ");
	        ordonnance = sc.nextLine();

	        if (ordonnance.isEmpty()) {
	            System.out.println("Erreur : L'ordonnance ne peut pas être vide. Veuillez entrer une ordonnance.");
	        } else {
	            break;
	        }
	    }

		System.out.println("- L'ID de patient de ce dossier ~> ");
		int idPatient=sc.nextInt();
		System.out.println("- L'ID de Medecin de ce dossier ~> ");
		int idMedecin=sc.nextInt();
		return new Dossier(ordonnance, idPatient, idMedecin);

		
	}


	public static int saisieId() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- ID ~> ");
		int id=sc.nextInt();
		return id;
	}
	
	public static String saisieOrdonnance() {
		Scanner sc=new Scanner(System.in);
	    String ordonnance;
	    while (true) {
	        System.out.println("- Ordonnance ~> ");
	        ordonnance = sc.nextLine();

	        if (ordonnance.isEmpty()) {
	            System.out.println("Erreur : L'ordonnance ne peut pas être vide. Veuillez entrer une ordonnance.");
	        } else {
	            break;
	        }
	    }
		return ordonnance;
	}
	
	public static int saisieidPatient() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- Le patient de ce dossier ~> ");
		int idPatient=sc.nextInt();
		return idPatient;
	}
	
	public static int saisieidMedecin() {
		Scanner sc=new Scanner(System.in);
		System.out.println("- Le Medecin de ce dossier ~> ");
		int idMedecin=sc.nextInt();
		return idMedecin;
	}

}
