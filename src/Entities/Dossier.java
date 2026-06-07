package Entities;

public class Dossier {
	private int id;
	private String ordonnance;
	private int idPatient;
	private int idMedcin;
	
	public Dossier() {
	}
	
	
	public Dossier(String ordonnance, int idPatient, int idMedcin) {
		this.ordonnance = ordonnance;
		this.idPatient = idPatient;
		this.idMedcin = idMedcin;
	}
	
	

	public Dossier(int id, String ordonnance, int idPatient, int idMedcin) {
		super();
		this.id = id;
		this.ordonnance = ordonnance;
		this.idPatient = idPatient;
		this.idMedcin = idMedcin;
	}


	public int getIdPatient() {
		return idPatient;
	}




	public void setIdPatient(int idPatient) {
		this.idPatient = idPatient;
	}




	public int getIdMedcin() {
		return idMedcin;
	}




	public void setIdMedcin(int idMedcin) {
		this.idMedcin = idMedcin;
	}




	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getOrdonnance() {
		return ordonnance;
	}
	public void setOrdonnance(String ordonnance) {
		this.ordonnance = ordonnance;
	}




	@Override
	public String toString() {
		return " ~ Dossier ~  id ~> " + id + ", ordonnance ~> " + ordonnance + ", Id Patient ~> " + idPatient + ", Id Medcin ~> "
				+ idMedcin ;
	}

	
	
	

}
