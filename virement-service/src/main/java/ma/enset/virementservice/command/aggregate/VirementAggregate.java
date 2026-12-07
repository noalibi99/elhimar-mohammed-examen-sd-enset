package ma.enset.virementservice.command.aggregate;

import lombok.NoArgsConstructor;
import ma.enset.virementservice.common.CreateVirementCommand;
import ma.enset.virementservice.common.UpdateVirementStatusCommand;
import ma.enset.virementservice.common.VirementCreatedEvent;
import ma.enset.virementservice.common.VirementStatusUpdatedEvent;
import ma.enset.virementservice.enums.StatutVirement;
import ma.enset.virementservice.enums.TypeVirement;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.LocalDateTime;

@Aggregate
@NoArgsConstructor
public class VirementAggregate {

    @AggregateIdentifier
    private String id;
    private String beneficiaireId;
    private String ribSource;
    private double montant;
    private String description;
    private LocalDateTime date;
    private TypeVirement type;
    private StatutVirement statut;

    @CommandHandler
    public VirementAggregate(CreateVirementCommand command) {
        if (command.getBeneficiaireId() == null || command.getBeneficiaireId().isBlank()) {
            throw new IllegalArgumentException("L'identifiant du bénéficiaire est obligatoire.");
        }
        if (command.getRibSource() == null || command.getRibSource().isBlank()) {
            throw new IllegalArgumentException("Le RIB du compte source est obligatoire.");
        }
        if (command.getType() == null) {
            throw new IllegalArgumentException("Le type de virement est obligatoire.");
        }
        if (command.getMontant() <= 100) {
            throw new IllegalArgumentException("Le montant doit être strictement supérieur à 100 DH.");
        }
        if (!hasSufficientBalance(command.getRibSource(), command.getMontant())) {
            throw new IllegalArgumentException("Solde insuffisant pour effectuer ce virement.");
        }

        AggregateLifecycle.apply(new VirementCreatedEvent(
                command.getId(),
                command.getBeneficiaireId(),
                command.getRibSource(),
                command.getMontant(),
                command.getDescription(),
                LocalDateTime.now(),
                command.getType(),
                StatutVirement.PENDING
        ));
    }

    @CommandHandler
    public void handle(UpdateVirementStatusCommand command) {
        if (this.statut != StatutVirement.PENDING
                || command.getStatut() == null
                || command.getStatut() == StatutVirement.PENDING) {
            throw new IllegalStateException(
                    "Transition d'état non autorisée : " + this.statut + " -> " + command.getStatut()
            );
        }

        AggregateLifecycle.apply(new VirementStatusUpdatedEvent(
                command.getId(),
                command.getStatut()
        ));
    }

    @EventSourcingHandler
    public void on(VirementCreatedEvent event) {
        this.id = event.getId();
        this.beneficiaireId = event.getBeneficiaireId();
        this.ribSource = event.getRibSource();
        this.montant = event.getMontant();
        this.description = event.getDescription();
        this.date = event.getDate();
        this.type = event.getType();
        this.statut = event.getStatut();
    }

    @EventSourcingHandler
    public void on(VirementStatusUpdatedEvent event) {
        this.statut = event.getStatut();
    }

    private boolean hasSufficientBalance(String ribSource, double montant) {
        // Simulation de la vérification du solde du compte source
        double soldeSimule = ribSource.startsWith("9999") ? 200.0 : 10000.0;
        return soldeSimule >= montant;
    }
}
