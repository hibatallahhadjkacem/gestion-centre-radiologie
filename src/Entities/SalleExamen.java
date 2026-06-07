package Entities;

import java.util.Arrays;
import java.util.List;
import java.util.Locale.Category;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
@JsonIgnoreProperties(ignoreUnknown = true)
public class SalleExamen {
	private int id;
	private String nomSalle;
	private String occupe;
	private Categorie typeExamen;
	private List< Examen> examens;
	
	public SalleExamen() {
		
	}

	public SalleExamen(String nomSalle,String occupe,Categorie typeExamen) {
		this.nomSalle = nomSalle;
		this.occupe=occupe;
		this.typeExamen=typeExamen;
		
	}
	public SalleExamen(String nomSalle,Categorie typeExamen) {
		this.nomSalle = nomSalle;
		this.typeExamen=typeExamen;
		
	}
	

	public SalleExamen(int id, String nomSalle,String occupe, List<Examen> examens,Categorie typeExamen) {
		this.id = id;
		this.nomSalle = nomSalle;
		this.examens = examens;
		this.occupe=occupe;
		this.typeExamen=typeExamen;

	}

	public Categorie getTypeExamen() {
		return typeExamen;
	}

	public void setTypeExamen(Categorie typeExamen) {
		this.typeExamen = typeExamen;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNomSalle() {
		return nomSalle;
	}

	public void setNomSalle(String nomSalle) {
		this.nomSalle = nomSalle;
	}

	public List<Examen> getExamens() {
		return examens;
	}

	public void setExamens(List<Examen> examens) {
		this.examens = examens;
	}
	
	

	public String getOccupe() {
		return occupe;
	}

	public void setOccupe(String occupe) {
		this.occupe = occupe;
	}

	@Override
	public String toString() {
		return " ~ SalleExamen ~  id ~> " + id + ", nomSalle ~> " + nomSalle + ", occupe ~> " + occupe + ", type Examen ~> " + typeExamen
				+ ", examens ~> " + examens ;
	}
	
	
	
	
	
	
	
	
	

}
