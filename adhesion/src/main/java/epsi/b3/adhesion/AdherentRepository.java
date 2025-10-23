package epsi.b3.adhesion;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AdherentRepository extends JpaRepository<Adherent, Long> {
    // Tu peux ajouter des requêtes personnalisées si besoin
    public Adherent getById (int id);
    
}