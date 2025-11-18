package bts.sio.azurimmo.controller;

import bts.sio.azurimmo.model.Appartement;
import bts.sio.azurimmo.model.Batiment;
import bts.sio.azurimmo.service.BatimentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/batiments")
public class BatimentController {
	
	@Autowired
    private BatimentService batimentService;

  
	//Lister les bâtiments par ville
    @GetMapping("/ville/{ville}")
    public List<Batiment> listerBatimentsParVille(@PathVariable String ville) {
        return batimentService.findByVille(ville);
    }
   
    
    @GetMapping("/")
    public List<Batiment> getAllBatiments() {
        return batimentService.findAllBatiments();
    }
    
    @GetMapping("/id/{batimentId}")
    public Optional<Batiment> getBatiment(@PathVariable long batimentId) {
        return batimentService.findBatiment(batimentId);
    }
    
    @PostMapping("/")
    public Batiment createBatiment(@RequestBody Batiment batiment) {
        return batimentService.saveBatiment(batiment);
    }
    
    
    @PutMapping("/{batimentId}")
    public Batiment updateBatiment(@RequestBody Batiment batiment) {
        return batimentService.saveBatiment(batiment);
    }
    
    

}
