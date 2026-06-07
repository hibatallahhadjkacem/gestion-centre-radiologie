package Repositories;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Entities.SalleExamen;


public class SalleExamenRepositories {
    private static final String FILE_PATH = "SalleExamen.json";
    private final ObjectMapper mapper = new ObjectMapper();

    public List<SalleExamen> findAll() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return new ArrayList<>();
            return mapper.readValue(file, new TypeReference<List<SalleExamen>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

   
    public void saveAll(List<SalleExamen> sexamen) {
        try {
            mapper.writeValue(new File(FILE_PATH), sexamen);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public SalleExamen findById(int id) {
        return findAll().stream()
                .filter(sexamen -> sexamen.getId() == id)
                .findFirst()
                .orElse(null);
    }

    
    public boolean deleteById(int id) {
        List<SalleExamen> sexamens = findAll();
        boolean removed = sexamens.removeIf(sexamen -> sexamen.getId() == id);
        if (removed) saveAll(sexamens);
        return removed;
    }

   
    public void deleteAll() {
        saveAll(new ArrayList<>());
    }
  
  
    public void save(SalleExamen salleExamen) {
        List<SalleExamen> salleExamens = findAll(); 

        // si ID existe 
        boolean found = false;
        for (int i = 0; i < salleExamens.size(); i++) {
            if (salleExamens.get(i).getId() == salleExamen.getId()) {
                // Si trouvé, mettre à jour le rendez-vous existant
            	salleExamens.set(i, salleExamen);
                found = true;
                break;
            }
        }


        if (!found) {
        	salleExamens.add(salleExamen);
        }

        try {
            mapper.writeValue(new File(FILE_PATH), salleExamens);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }




/////////
  

}
