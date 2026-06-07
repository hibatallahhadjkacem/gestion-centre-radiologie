package Repositories;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import Entities.CompteRendu;
import Entities.MedecinRadiologue;
import Entities.Staff;



public class MedecinRadiologueRepositories {
	
	private static final String FILE_PATH = "MedecinRadiologue.json";
	private final ObjectMapper mapper = new ObjectMapper()
		    .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    
    private final CompteRenduRepositories compteRenduRepositories=new CompteRenduRepositories();
    
    ///
    public void associerCompteRendusAuxMedecinRadiologues() {
    List<MedecinRadiologue> medecinRadiologues = findAll();
    
    List<CompteRendu> compteRendus = compteRenduRepositories.findAll();
    
    ///
    for (MedecinRadiologue medecinRadiologue : medecinRadiologues) {
        List<CompteRendu> compteRendusAssocies = compteRendus.stream()
            .filter(compteRendu -> compteRendu.getIdMedcin() == medecinRadiologue.getId())
            .collect(Collectors.toList());
        medecinRadiologue.setComteRendu(compteRendusAssocies); // Supposons que Patient a un attribut 'dossiers'
    }

   
    saveAll(medecinRadiologues);

}
    
    
    //


   public List<MedecinRadiologue> findAll() {
	    try {
	        File file = new File(FILE_PATH);
	        if (!file.exists()) return new ArrayList<>();
	        // Désérialisation avec ObjectMapper
	        List<MedecinRadiologue> medecins = mapper.readValue(file, new TypeReference<List<MedecinRadiologue>>() {});
	        return medecins;
	    } catch (Exception e) {
	        e.printStackTrace();
	        return new ArrayList<>();
	    }
	}
   
    public void saveAll(List<MedecinRadiologue> medecinRadiologues) {
        try {
            mapper.writeValue(new File(FILE_PATH), medecinRadiologues);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public MedecinRadiologue findById(int id) {
        return findAll().stream()
                .filter(medecinRadiologue -> medecinRadiologue.getId() == id)
                .findFirst()
                .orElse(null);
    }

    
    public boolean deleteById(int id) {
        List<MedecinRadiologue> medecinRadiologues = findAll();
        boolean removed = medecinRadiologues.removeIf(medecinRadiologue -> medecinRadiologue.getId() == id);
        if (removed) saveAll(medecinRadiologues);
        return removed;
    }

   
    public void deleteAll() {
        saveAll(new ArrayList<>());
    }

    
    
    

}
