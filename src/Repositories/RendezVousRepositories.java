package Repositories;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale.Category;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Entities.Categorie;
import Entities.RendezVous;



public class RendezVousRepositories {
	
    private static final String FILE_PATH = "RendezVous.json";
    private final ObjectMapper mapper = new ObjectMapper();
    
    public List<RendezVous> findAll() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return new ArrayList<>();
            return mapper.readValue(file, new TypeReference<List<RendezVous>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

   
    public void saveAll(List<RendezVous> rendezVous) {
        try {
            mapper.writeValue(new File(FILE_PATH), rendezVous);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public RendezVous findById(int id) {
        return findAll().stream()
                .filter(rendezVous -> rendezVous.getId() == id)
                .findFirst()
                .orElse(null);
    }

    
    public boolean deleteById(int id) {
        List<RendezVous> rendezvous = findAll();
        boolean removed = rendezvous.removeIf(rendezVous -> rendezVous.getId() == id);
        if (removed) saveAll(rendezvous);
        return removed;
    }

   
    public void deleteAll() {
        saveAll(new ArrayList<>());
    }
    
    public void save(RendezVous rendezVous) {
        List<RendezVous> rendezVouss = findAll(); // Récupérer tous les rendez-vous actuels

        // Chercher si un rendez-vous avec le même ID existe déjà
        boolean found = false;
        for (int i = 0; i < rendezVouss.size(); i++) {
            if (rendezVouss.get(i).getId() == rendezVous.getId()) {
                // Si trouvé, mettre à jour le rendez-vous existant
                rendezVouss.set(i, rendezVous);
                found = true;
                break;
            }
        }

        // Si le rendez-vous n'existe pas, on l'ajoute à la liste
        if (!found) {
            rendezVouss.add(rendezVous);
        }

        // Sauvegarde de la liste mise à jour dans le fichier
        try {
            mapper.writeValue(new File(FILE_PATH), rendezVouss);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    
  

/////////
   

}
