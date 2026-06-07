package Repositories;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Entities.Depense;


public class DepenseRepositories {
	private static final String FILE_PATH = "Depense.json";
    private final ObjectMapper mapper = new ObjectMapper();
    
    public List<Depense> findAll() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return new ArrayList<>();
            return mapper.readValue(file, new TypeReference<List<Depense>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

   
    public void saveAll(List<Depense> depense) {
        try {
            mapper.writeValue(new File(FILE_PATH), depense);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public Depense findById(int id) {
        return findAll().stream()
                .filter(depense -> depense.getId() == id)
                .findFirst()
                .orElse(null);
    }

    
    public boolean deleteById(int id) {
        List<Depense> depenses = findAll();
        boolean removed = depenses.removeIf(depense -> depense.getId() == id);
        if (removed) saveAll(depenses);
        return removed;
    }

   
    public void deleteAll() {
        saveAll(new ArrayList<>());
    }
    
   

}
