package ma.enset.virementservice.query.service;

import lombok.RequiredArgsConstructor;
import ma.enset.virementservice.common.*;
import ma.enset.virementservice.query.entity.Virement;
import ma.enset.virementservice.query.repository.VirementRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VirementQueryHandler {

    private final VirementRepository virementRepository;

    @EventHandler
    public void on(VirementCreatedEvent event) {
        Virement virement = Virement.builder()
                .id(event.getId())
                .beneficiaireId(event.getBeneficiaireId())
                .ribSource(event.getRibSource())
                .montant(event.getMontant())
                .description(event.getDescription())
                .date(event.getDate())
                .type(event.getType())
                .statut(event.getStatut())
                .build();
        virementRepository.save(virement);
    }

    @EventHandler
    public void on(VirementStatusUpdatedEvent event) {
        virementRepository.findById(event.getId()).ifPresent(virement -> {
            virement.setStatut(event.getStatut());
            virementRepository.save(virement);
        });
    }

    @QueryHandler
    public List<Virement> handle(GetAllVirementsQuery query) {
        return virementRepository.findAll();
    }

    @QueryHandler
    public Virement handle(GetVirementByIdQuery query) {
        return virementRepository.findById(query.getId())
                .orElseThrow(() -> new IllegalArgumentException("Virement introuvable : " + query.getId()));
    }

    @QueryHandler
    public List<Virement> handle(GetVirementsByBeneficiaireQuery query) {
        return virementRepository.findByBeneficiaireId(query.getBeneficiaireId());
    }
}
