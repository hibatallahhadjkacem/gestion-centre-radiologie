package Entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)

public class Examen {
	private int id;
	private Categorie categorie;
	private String dateExamen;
	private int idSalleExamen;
	private long dureeExamen;
	private int idRendezVous;
	private List<Technicien> techniciens;
	private List<MedecinRadiologue> medecinRadiologues;

 



	public Examen(Categorie categorie, String dateExamen, int idSalleExamen, long dureeExamen, int idRendezVous,
			List<Technicien> techniciens, List<MedecinRadiologue> medecinRadiologues) {
		super();
		this.categorie = categorie;
		this.dateExamen = dateExamen;
		this.idSalleExamen = idSalleExamen;
		this.dureeExamen = dureeExamen;
		this.idRendezVous = idRendezVous;
		this.techniciens = techniciens;
		this.medecinRadiologues = medecinRadiologues;
	}


	public Examen(int id, Categorie categorie, String dateExamen, int idSalleExamen, long dureeExamen, int idRendezVous,
			List<Technicien> techniciens, List<MedecinRadiologue> medecinRadiologues) {
		this.id = id;
		this.categorie = categorie;
		this.dateExamen = dateExamen;
		this.idSalleExamen = idSalleExamen;
		this.dureeExamen = dureeExamen;
		this.idRendezVous = idRendezVous;
		this.techniciens = techniciens;
		this.medecinRadiologues = medecinRadiologues;
	}


	public List<Technicien> getTechniciens() {
		return techniciens;
	}


	public void setTechniciens(List<Technicien> techniciens) {
		this.techniciens = techniciens;
	}


	public List<MedecinRadiologue> getMedecinRadiologues() {
		return medecinRadiologues;
	}


	public void setMedecinRadiologues(List<MedecinRadiologue> medecinRadiologues) {
		this.medecinRadiologues = medecinRadiologues;
	}


	public Examen() {
	}
	
	
	public Examen(Categorie categorie, String dateExamen, int idSalleExamen,long dureeExamen,int idRendezVous) {
		this.categorie = categorie;
		this.dateExamen = dateExamen;
		this.idSalleExamen = idSalleExamen;
		this.dureeExamen=dureeExamen;
		this.idRendezVous=idRendezVous;
	}
	
	
	
	

	public Examen(Categorie categorie, String dateExamen,long dureeExamen ,int idRendezVous) {
		this.categorie = categorie;
		this.dateExamen = dateExamen;
		this.dureeExamen=dureeExamen;
		this.idRendezVous=idRendezVous;

	}


	public Examen(int id, Categorie categorie, String dateExamen, int idSalleExamen,long dureeExamen,int idRendezVous) {
		this.id = id;
		this.categorie = categorie;
		this.dateExamen = dateExamen;
		this.idSalleExamen = idSalleExamen;
		this.dureeExamen=dureeExamen;
		this.idRendezVous=idRendezVous;

	}


	public int getIdRendezVous() {
		return idRendezVous;
	}


	public void setIdRendezVous(int idRendezVous) {
		this.idRendezVous = idRendezVous;
	}


	public long getDureeExamen() {
		return dureeExamen;
	}


	public void setDureeExamen(long dureeExamen) {
		this.dureeExamen = dureeExamen;
	}


	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Categorie getCategorie() {
		return categorie;
	}
	public void setCategorie(Categorie categorie) {
		this.categorie = categorie;
	}
	
	
	public String getDateExamen() {
		return dateExamen;
	}
	public void setDateExamen(String dateExamen) {
		this.dateExamen = dateExamen;
	}
	public int getIdSalleExamen() {
		return idSalleExamen;
	}
	public void setIdSalleExamen(int idSalleExamen) {
		this.idSalleExamen = idSalleExamen;
	}
	@Override
	public String toString() {
		return " ~ Examen ~ id ~> " + id + ", categorie ~> " + categorie + ", date Examen ~> " + dateExamen + ", Id Salle Examen ~> "
				+ idSalleExamen + ", duree Examen ~> " + dureeExamen + ", idRendezVous ~> " + idRendezVous  + ", techniciens ~> "
				+ techniciens + ", medecinRadiologues ~> " + medecinRadiologues ;
	}
	
	

}
