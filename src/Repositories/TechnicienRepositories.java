package Repositories;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import Entities.Technicien;


public class TechnicienRepositories {
	
	private static final String FILE_PATH = "Technicien.json";
	private final ObjectMapper mapper = new ObjectMapper()
		    .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    public List<Technicien> findAll() {
	    try {
	        File file = new File(FILE_PATH);
	        if (!file.exists()) return new ArrayList<>();
	        List<Technicien> techniciens = mapper.readValue(file, new TypeReference<List<Technicien>>() {});
	        return techniciens;
	    } catch (Exception e) {
	        e.printStackTrace();
	        return new ArrayList<>();
	    }
	}
   
   public void saveAll(List<Technicien> techniciens) {
        try {
            mapper.writeValue(new File(FILE_PATH), techniciens);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

	
	

    public Technicien findById(int id) {
        return findAll().stream()
                .filter(technicien -> technicien.getId() == id)
                .findFirst()
                .orElse(null);
    }

    
    public boolean deleteById(int id) {
        List<Technicien> techniciens = findAll();
        boolean removed = techniciens.removeIf(technicien -> technicien.getId() == id);
        if (removed) saveAll(techniciens);
        return removed;
    }

   
    public void deleteAll() {
        saveAll(new ArrayList<>());
    }

    
    
   
}
