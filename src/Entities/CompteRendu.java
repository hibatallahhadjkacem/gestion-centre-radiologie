package Entities;


public class CompteRendu {
	private int id;
	private String resultat;
	private String dateCompteRendu;
	private int idMedcin;
	private int idPatient;

	
	public CompteRendu() {
	}
	
	
	public CompteRendu(String resultat, String dateCompteRendu, int idMedcin,int idPatient) {
		this.resultat = resultat;
		this.dateCompteRendu = dateCompteRendu;
		this.idMedcin = idMedcin;
		this.idPatient=idPatient;
	}
	
	

	public CompteRendu(int id, String resultat, String dateCompteRendu, int idMedcin,int idPatient) {
		this.id = id;
		this.resultat = resultat;
		this.dateCompteRendu = dateCompteRendu;
		this.idMedcin = idMedcin;
		this.idPatient=idPatient;

	}


	public int getIdPatient() {
		return idPatient;
	}


	public void setIdPatient(int idPatient) {
		this.idPatient = idPatient;
	}


	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getResultat() {
		return resultat;
	}
	public void setResultat(String resultat) {
		this.resultat = resultat;
	}
	public String getDateCompteRendu() {
		return dateCompteRendu;
	}
	public void setDateCompteRendu(String dateCompteRendu) {
		this.dateCompteRendu = dateCompteRendu;
	}
	
	

	public int getIdMedcin() {
		return idMedcin;
	}


	public void setIdMedcin(int idMedcin) {
		this.idMedcin = idMedcin;
	}


	@Override
	public String toString() {
		return " ~ CompteRendu ~  id ~> " + id + ", resultat ~> " + resultat + ", date Compte Rendu ~> " + dateCompteRendu
				+ ", idMedcin ~> " + idMedcin + ", idPatient ~> " + idPatient ;
	}
	
	

}
