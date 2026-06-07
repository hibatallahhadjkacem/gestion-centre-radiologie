package Entities;

import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
@JsonIgnoreProperties(ignoreUnknown = true)

public class MedecinRadiologue extends Staff {
    @JsonProperty("comteRendu")

	private List< CompteRendu> comteRendu;
    
    @JsonProperty("idExamen")
    private int idExamen;
	
	
	

	public MedecinRadiologue() {
	}

	

	public MedecinRadiologue(int id, int cIN, String nom, String prenom, String tel, float salaire,int idExamen,
			List<CompteRendu> comteRendu) {
		super(id, cIN, nom, prenom, tel, salaire);
		this.idExamen=idExamen;
		this.comteRendu = comteRendu;
	}
	
	
	

	public MedecinRadiologue(int cIN, String nom, String prenom, String tel, float salaire,int idExamen,
			List<CompteRendu> comteRendu) {
		super(cIN, nom, prenom, tel, salaire);
		this.idExamen=idExamen;
		this.comteRendu = comteRendu;
	}
	
	

	public MedecinRadiologue(int cIN, String nom, String prenom, String tel, float salaire,int idExamen) {
		super(cIN, nom, prenom, tel, salaire);
		this.idExamen=idExamen;
	}


	public int getIdExamen() {
		return idExamen;
	}



	public void setIdExamen(int idExamen) {
		this.idExamen = idExamen;
	}

	public List<CompteRendu> getComteRendu() {
		return comteRendu;
	}

	public void setComteRendu(List<CompteRendu> comteRendu) {
		this.comteRendu = comteRendu;
	}
	
	
	@Override
	public String toString() {
		return "~ MedecinRadiologue ~"+super.toString()+"comteRendu ~> " + comteRendu + ", idExamen ~> " + idExamen ;
	}
	
	
	
	
	
	
	

}
