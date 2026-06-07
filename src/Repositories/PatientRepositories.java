package Repositories;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Entities.CompteRendu;
import Entities.Dossier;
import Entities.Patient;
import Entities.RendezVous;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PatientRepositories {
    private static final String FILE_PATH = "patients.json";
    private final ObjectMapper mapper = new ObjectMapper();
    //
    private final DossierRepositories dossierRepositories = new DossierRepositories();
    private final RendezVousRepositories rendezVousRepositories=new RendezVousRepositories();
    private final CompteRenduRepositories compteRenduRepositories=new CompteRenduRepositories();

    public void associerDossiersAuxPatients() {
        // Récupérer tous les patients et tous les dossiers
        List<Patient> patients = findAll();
        List<Dossier> dossiers = dossierRepositories.findAll();

        // Associer les dossiers à chaque patient
        for (Patient patient : patients) {
            List<Dossier> dossiersAssocies = dossiers.stream()
                .filter(dossier -> dossier.getIdPatient() == patient.getId())
                .collect(Collectors.toList());
            patient.setDossiers(dossiersAssocies); // Supposons que Patient a un attribut 'dossiers'
        }

        // Sauvegarder les patients avec les dossiers mis à jour
        saveAll(patients);
    }

    //
    
    public void associerRendezVousAuxPatients() {
       
        List<Patient> patients = findAll();
        List<RendezVous> rendezVous = rendezVousRepositories.findAll();

        for (Patient patient : patients) {
            List<RendezVous> rendezvousAssocies = rendezVous.stream()
                .filter(rendezvous -> rendezvous.getIdPatient() == patient.getId())
                .collect(Collectors.toList());
            patient.setRendezVous(rendezvousAssocies); 
        }

        saveAll(patients);
    }

    //
    
    public void associerCompteRendusAuxPatient() {
    List<Patient> patients = findAll();
    
    List<CompteRendu> compteRendus = compteRenduRepositories.findAll();
    
    ///
    for (Patient patient : patients) {
        List<CompteRendu> compteRendusAssocies = compteRendus.stream()
            .filter(compteRendu -> compteRendu.getIdPatient() == patient.getId())
            .collect(Collectors.toList());
        patient.setCompteRendu(compteRendusAssocies); 
    }

   
    saveAll(patients);

}
    
    
    //
   

   
    public List<Patient> findAll() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return new ArrayList<>();
            return mapper.readValue(file, new TypeReference<List<Patient>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

   
    public void saveAll(List<Patient> patients) {
        try {
            mapper.writeValue(new File(FILE_PATH), patients);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public Patient findById(int id) {
        return findAll().stream()
                .filter(patient -> patient.getId() == id)
                .findFirst()
                .orElse(null);
    }

    
    public boolean deleteById(int id) {
        List<Patient> patients = findAll();
        boolean removed = patients.removeIf(patient -> patient.getId() == id);
        if (removed) saveAll(patients);
        return removed;
    }

   
    public void deleteAll() {
        saveAll(new ArrayList<>());
    }

    
   
   
    
}
