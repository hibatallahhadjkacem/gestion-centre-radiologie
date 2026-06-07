package Entities;


public class RendezVous {
	private int id;
	private String dateRendezVous;
	private int idPatient;
	private Categorie categorie;
	private int dureeExamen;
	public int getDureeExamen() {
		return dureeExamen;
	}
	public void setDureeExamen(int dureeExamen) {
		this.dureeExamen = dureeExamen;
	}
	public RendezVous(String dateRendezVous) {
		this.dateRendezVous = dateRendezVous;
	}
	public RendezVous() {
	}
	public RendezVous(int id, String dateRendezVous, int idPatient, Categorie categorie) {
		this.id = id;
		this.dateRendezVous = dateRendezVous;
		this.idPatient = idPatient;
		this.categorie = categorie;

		
	}
	public RendezVous(String dateRendezVous, int idPatient, Categorie categorie) {
		this.dateRendezVous = dateRendezVous;
		this.idPatient = idPatient;
		this.categorie = categorie;
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getDateRendezVous() {
		return dateRendezVous;
	}
	public void setDateRendezVous(String dateRendezVous) {
		this.dateRendezVous = dateRendezVous;
	}
	public int getIdPatient() {
		return idPatient;
	}
	public void setIdPatient(int idPatient) {
		this.idPatient = idPatient;
	}

	public Categorie getCategorie() {
		return categorie;
	}
	public void setCategorie(Categorie categorie) {
		this.categorie = categorie;
	}
	@Override
	public String toString() {
		return " ~ RendezVous ~ id ~> " + id + ", dateRendezVous ~> " + dateRendezVous + ", idPatient ~> " + idPatient
				+ ", categorie ~> " + categorie + ", dureeExamen ~> " + dureeExamen ;
	}
	
	
	

}
