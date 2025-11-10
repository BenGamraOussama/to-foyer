package tn.esprit.tpfoyer.RestController;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.entity.Universite;
import tn.esprit.tpfoyer.service.IUniversiteService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/universite")
public class UniversiteController {

    private final IUniversiteService universiteService;

    @GetMapping
    public List<Universite> getUniversites() {
        return universiteService.findAllUniversites();
    }

    @GetMapping("/{universite-id}")
    public Universite findUniversiteById(@PathVariable("universite-id") Long idUniversite) {
        return universiteService.findUniversite(idUniversite);
    }

    @PostMapping
    public Universite addUniversite(@RequestBody Universite universite) {
        return universiteService.addOrUpdateUniversite(universite);
    }

    @PutMapping
    public Universite updateUniversite(@RequestBody Universite universite) {
        return universiteService.addOrUpdateUniversite(universite);
    }

    @DeleteMapping("/{universite-id}")
    public void removeUniversite(@PathVariable("universite-id") Long idUniversite) {
        universiteService.removeUniversite(idUniversite);
    }
}
