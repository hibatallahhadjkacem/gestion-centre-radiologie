package Repositories;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Entities.Categorie;
import Entities.Examen;
import Entities.MedecinRadiologue;
import Entities.Staff;
import Entities.Technicien;


public class ExamenRepositories {
	
	private static final String FILE_PATH = "Examen.json";
    private final ObjectMapper mapper = new ObjectMapper();
    
    private final TechnicienRepositories technicienRepositories=new TechnicienRepositories();
    private final MedecinRadiologueRepositories medecinRadiologueRepositories=new MedecinRadiologueRepositories();

    public void associerTechniciensAuxExamen() {
        List<Examen> examens = findAll();
        List<Technicien> techniciens = technicienRepositories.findAll();

        for (Examen examen : examens) {
            List<Technicien> techniciensAssocies = techniciens.stream()
                .filter(technicien -> technicien.getIdExamen() == examen.getId())
                .collect(Collectors.toList());

            examen.setTechniciens(techniciensAssocies);
        }

        saveAll(examens);
    }
    
    public void associerMedecinsRadiologuesAuxExamen() {
        List<Examen> examens = findAll();
        List<MedecinRadiologue> medecinRadiologues = medecinRadiologueRepositories.findAll();

        for (Examen examen : examens) {
            List<MedecinRadiologue> medecinRadiologuesAssocies = medecinRadiologues.stream()
                .filter(medecinRadiologue -> medecinRadiologue.getIdExamen() == examen.getId())
                .collect(Collectors.toList());

            examen.setMedecinRadiologues(medecinRadiologuesAssocies);
        }

        saveAll(examens);
    }

    
    public List<Examen> findAll() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return new ArrayList<>();
            return mapper.readValue(file, new TypeReference<List<Examen>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

   
    public void saveAll(List<Examen> Examens) {
        try {
            mapper.writeValue(new File(FILE_PATH), Examens);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public Examen findById(int id) {
        return findAll().stream()
                .filter(examen -> examen.getId() == id)
                .findFirst()
                .orElse(null);
    }

    
    public boolean deleteById(int id) {
        List<Examen> examens = findAll();
        boolean removed = examens.removeIf(examen -> examen.getId() == id);
        if (removed) saveAll(examens);
        return removed;
    }

   
    public void deleteAll() {
        saveAll(new ArrayList<>());
    }
    

    
    public void save(Examen examen) {
        List<Examen> examens = findAll(); 

        // si ID existe 
        boolean found = false;
        for (int i = 0; i < examens.size(); i++) {
            if (examens.get(i).getId() == examen.getId()) {
                // Si trouvé, mettre à jour le rendez-vous existant
            	examens.set(i, examen);
                found = true;
                break;
            }
        }


        if (!found) {
        	examens.add(examen);
        }

        try {
            mapper.writeValue(new File(FILE_PATH), examens);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    

    
  


}
