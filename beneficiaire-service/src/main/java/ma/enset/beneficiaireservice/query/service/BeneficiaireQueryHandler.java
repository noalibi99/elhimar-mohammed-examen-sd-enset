package ma.enset.beneficiaireservice.query.service;

import lombok.RequiredArgsConstructor;
import ma.enset.beneficiaireservice.common.BeneficiaireCreatedEvent;
import ma.enset.beneficiaireservice.common.GetAllBeneficiairesQuery;
import ma.enset.beneficiaireservice.common.GetBeneficiaireByIdQuery;
import ma.enset.beneficiaireservice.query.entity.Beneficiaire;
import ma.enset.beneficiaireservice.query.repository.BeneficiaireRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BeneficiaireQueryHandler {

    private final BeneficiaireRepository beneficiaireRepository;

    @EventHandler
    public void on(BeneficiaireCreatedEvent event) {
        Beneficiaire beneficiaire = Beneficiaire.builder()
                .id(event.getId())
                .nom(event.getNom())
                .prenom(event.getPrenom())
                .rib(event.getRib())
                .type(event.getType())
                .build();
        beneficiaireRepository.save(beneficiaire);
    }

    @QueryHandler
    public List<Beneficiaire> handle(GetAllBeneficiairesQuery query) {
        return beneficiaireRepository.findAll();
    }

    @QueryHandler
    public Beneficiaire handle(GetBeneficiaireByIdQuery query) {
        return beneficiaireRepository.findById(query.getId())
                .orElseThrow(() -> new IllegalArgumentException("Bénéficiaire introuvable : " + query.getId()));
    }
}
