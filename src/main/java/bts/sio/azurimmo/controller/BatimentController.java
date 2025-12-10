package bts.sio.azurimmo.controller;

import bts.sio.azurimmo.dto.BatimentDto;
import bts.sio.azurimmo.mapper.BatimentMapper;
import bts.sio.azurimmo.model.Appartement;
import bts.sio.azurimmo.model.Batiment;
import bts.sio.azurimmo.service.BatimentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/batiments")
public class BatimentController {

    @Autowired
    private BatimentService batimentService;
    
    @Autowired
    private BatimentMapper batimentMapper;
    
    // Consulter un batiment et ses appartements
    @GetMapping("/uuid/{uuid}/appartements")
    public BatimentDto getBatimentEtAppartements(@PathVariable UUID uuid) {
        Batiment batiment = batimentService.findByUuid(uuid)
            .orElseThrow(() -> new RuntimeException("Batiment not found"));
        return batimentMapper.toDTO(batiment);
    }
    

    // Lister tous les bâtiments
    @GetMapping
    public List<Batiment> getAllBatiments() {
        return batimentService.findAllBatiments();
    }

    // Lister les bâtiments par ville
    @GetMapping("/ville/{ville}")
    public List<Batiment> listerBatimentsParVille(@PathVariable String ville) {
        return batimentService.findByVille(ville);
    }

    // Récupérer un bâtiment par ID
    @GetMapping("/id/{batimentId}")
    public Optional<Batiment> getBatiment(@PathVariable long batimentId) {
        return batimentService.findBatiment(batimentId);
    }

    // Récupérer un bâtiment par UUID
    @GetMapping("/uuid/{uuid}")
    public Batiment getBatimentByUuid(@PathVariable UUID uuid) {
        return batimentService.findByUuid(uuid)
                .orElse(null);
    }

    // Créer un bâtiment
    @PostMapping
    public Batiment createBatiment(@RequestBody Batiment batiment) {
        return batimentService.saveBatiment(batiment);
    }

    // Mettre à jour un bâtiment
    @PutMapping("/{batimentId}")
    public Batiment updateBatiment(@PathVariable Long batimentId, @RequestBody Batiment batiment) {
        batiment.setId(batimentId);
        return batimentService.saveBatiment(batiment);
    }
}