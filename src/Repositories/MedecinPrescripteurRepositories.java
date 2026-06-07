package Repositories;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Entities.Dossier;
import Entities.MedecinPrescripteur;

public class MedecinPrescripteurRepositories {
	
	private static final String FILE_PATH = "MedecinPrescripteur.json";
    private final ObjectMapper mapper = new ObjectMapper();
    //
    private final DossierRepositories dossierRepositories = new DossierRepositories();

    public void associerDossiersAuxMedecinPrescripteurs() {
        
        List<MedecinPrescripteur> medecinPrescripteurs = findAll();
        List<Dossier> dossiers = dossierRepositories.findAll();

        
        for (MedecinPrescripteur medecinPrescripteur : medecinPrescripteurs) {
            List<Dossier> dossiersAssocies = dossiers.stream()
                .filter(dossier -> dossier.getIdMedcin() == medecinPrescripteur.getId())
                .collect(Collectors.toList());
            medecinPrescripteur.setDossier(dossiersAssocies);
        }

        
        saveAll(medecinPrescripteurs);
    }

    //
   

   
    public List<MedecinPrescripteur> findAll() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return new ArrayList<>();
            return mapper.readValue(file, new TypeReference<List<MedecinPrescripteur>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

   
    public void saveAll(List<MedecinPrescripteur> medecinPrescripteurs) {
        try {
            mapper.writeValue(new File(FILE_PATH), medecinPrescripteurs);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public MedecinPrescripteur findById(int id) {
        return findAll().stream()
                .filter(medecinPrescripteur -> medecinPrescripteur.getId() == id)
                .findFirst()
                .orElse(null);
    }

    
    public boolean deleteById(int id) {
        List<MedecinPrescripteur> medecinPrescripteurs = findAll();
        boolean removed = medecinPrescripteurs.removeIf(medecinPrescripteur -> medecinPrescripteur.getId() == id);
        if (removed) saveAll(medecinPrescripteurs);
        return removed;
    }

   
    public void deleteAll() {
        saveAll(new ArrayList<>());
    }

    
    

}

