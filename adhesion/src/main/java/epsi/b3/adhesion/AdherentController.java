package epsi.b3.adhesion;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/routeAdherent")
public class AdherentController {

    private final AdherentRepository adherentRepository;
    public AdherentController(AdherentRepository adherentRepository) {
        this.adherentRepository = adherentRepository;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Adherent> getAdherentById(@PathVariable Long id) {
        Optional<Adherent> optionalAdherent = adherentRepository.findById(id);
        if (optionalAdherent.isPresent()) {
            return ResponseEntity.ok(optionalAdherent.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
