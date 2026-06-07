package Repositories;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Entities.Dossier;
import Entities.Patient;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
public class DossierRepositories {
	
	private static final String FILE_PATH = "dossier.json";
    private final ObjectMapper mapper = new ObjectMapper();

 
    public List<Dossier> findAll() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return new ArrayList<>();
            return mapper.readValue(file, new TypeReference<List<Dossier>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

   
    public void saveAll(List<Dossier> dossiers) {
        try {
            mapper.writeValue(new File(FILE_PATH), dossiers);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public Dossier findById(int id) {
        return findAll().stream()
                .filter(dossier -> dossier.getId() == id)
                .findFirst()
                .orElse(null);
    }

    
    public boolean deleteById(int id) {
        List<Dossier> dossiers = findAll();
        boolean removed = dossiers.removeIf(dossier -> dossier.getId() == id);
        if (removed) saveAll(dossiers);
        return removed;
    }

   
    public void deleteAll() {
        saveAll(new ArrayList<>());
    }

    
    

   

}
