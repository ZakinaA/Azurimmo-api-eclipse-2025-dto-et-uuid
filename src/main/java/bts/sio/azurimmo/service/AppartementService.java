package bts.sio.azurimmo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bts.sio.azurimmo.model.Appartement;
import bts.sio.azurimmo.repository.AppartementRepository;
import lombok.Data;


@Service
public class AppartementService {
	
	 @Autowired
	 private AppartementRepository appartementRepository;

	 public Appartement saveAppartement(Appartement appartement) {
		 if (appartement.getId() == 0) {
			 appartement.setId(null);  // Ignorer l'ID et laisser la base gérer
	        }
	        return appartementRepository.save(appartement);
	    }
	 
	 
	 public List<Appartement> getAppartements() {
	     return appartementRepository.findAll();
	 }
	 
	 public List<Appartement> findByVille(String ville) {
	     return appartementRepository.findByBatiment_Ville(ville);
	 }
	 
	 public List<Appartement> findBySurfaceGreaterThan(float surface) {
		 return appartementRepository.findBySurfaceGreaterThan(surface);
	 }
	 
	 public List<Appartement> findBySurface(float surface) {
		 float roundedSurface = Math.round(surface * 100.0f) / 100.0f;
		 return appartementRepository.findBySurface(roundedSurface);
	 }
	 
	 
	 public List<Appartement> getAppartementsParBatiment(long id) {
	        return appartementRepository.findByBatiment_Id(id);
	 }


}
