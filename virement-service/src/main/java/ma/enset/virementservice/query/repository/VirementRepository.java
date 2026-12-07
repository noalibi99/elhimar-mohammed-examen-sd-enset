package ma.enset.virementservice.query.repository;

import ma.enset.virementservice.query.entity.Virement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VirementRepository extends JpaRepository<Virement, String> {
    List<Virement> findByBeneficiaireId(String beneficiaireId);
}
