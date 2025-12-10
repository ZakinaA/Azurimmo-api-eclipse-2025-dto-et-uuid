package bts.sio.azurimmo.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bts.sio.azurimmo.model.Appartement;
import bts.sio.azurimmo.model.Batiment;
import bts.sio.azurimmo.repository.AppartementRepository;
import bts.sio.azurimmo.repository.BatimentRepository;
import lombok.Data;


@Service
public class BatimentService {
	
	@Autowired
    private BatimentRepository batimentRepository;

    /*public Batiment saveBatiment(Batiment batiment) {
    	Batiment savedBatiment = batimentRepository.save(batiment);
        return savedBatiment;
    }*/
	
	public Batiment saveBatiment(Batiment batiment) {
	    // JPA gère automatiquement création vs mise à jour
	    // Si id est null → INSERT
	    // Si id existe → UPDATE
	    return batimentRepository.save(batiment);
	}
    
    public List<Batiment> findByVille(String ville) {
        return batimentRepository.findByVille(ville);
    }
    
    public List<Batiment> findAllBatiments() {
        return batimentRepository.findAll();
    }
    
    public Optional<Batiment> findBatiment(Long id) {
        return batimentRepository.findById(id);
    }
    public Optional<Batiment> findByUuid(UUID uuid) {
        return batimentRepository.findByUuid(uuid);
    }


}