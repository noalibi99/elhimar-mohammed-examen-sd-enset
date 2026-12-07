package ma.enset.beneficiaireservice.query.repository;

import ma.enset.beneficiaireservice.query.entity.Beneficiaire;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaireRepository extends JpaRepository<Beneficiaire, String> {
}
