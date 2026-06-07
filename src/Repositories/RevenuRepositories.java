package Repositories;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Entities.Revenu;



public class RevenuRepositories {
    private static final String FILE_PATH = "Revenu.json";
    private final ObjectMapper mapper = new ObjectMapper();
    
    public List<Revenu> findAll() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return new ArrayList<>();
            return mapper.readValue(file, new TypeReference<List<Revenu>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

   
    public void saveAll(List<Revenu> revenu) {
        try {
            mapper.writeValue(new File(FILE_PATH), revenu);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public Revenu findById(int id) {
        return findAll().stream()
                .filter(revenu -> revenu.getId() == id)
                .findFirst()
                .orElse(null);
    }

    
    public boolean deleteById(int id) {
        List<Revenu> revenus = findAll();
        boolean removed = revenus.removeIf(revenu -> revenu.getId() == id);
        if (removed) saveAll(revenus);
        return removed;
    }

   
    public void deleteAll() {
        saveAll(new ArrayList<>());
    }
    
    

}
