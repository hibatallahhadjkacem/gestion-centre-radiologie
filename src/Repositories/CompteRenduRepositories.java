package Repositories;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Entities.CompteRendu;





public class CompteRenduRepositories {
	
    private static final String FILE_PATH = "CompteRendu.json";
    private final ObjectMapper mapper = new ObjectMapper();
    
    public List<CompteRendu> findAll() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return new ArrayList<>();
            return mapper.readValue(file, new TypeReference<List<CompteRendu>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

   
    public void saveAll(List<CompteRendu> rendezVous) {
        try {
            mapper.writeValue(new File(FILE_PATH), rendezVous);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public CompteRendu findById(int id) {
        return findAll().stream()
                .filter(compteRendu -> compteRendu.getId() == id)
                .findFirst()
                .orElse(null);
    }

    
    public boolean deleteById(int id) {
        List<CompteRendu> compteRendus = findAll();
        boolean removed = compteRendus.removeIf(compteRendu -> compteRendu.getId() == id);
        if (removed) saveAll(compteRendus);
        return removed;
    }

   
    public void deleteAll() {
        saveAll(new ArrayList<>());
    }
    
   
}
