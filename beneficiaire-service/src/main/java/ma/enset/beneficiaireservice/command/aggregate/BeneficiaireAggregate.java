package ma.enset.beneficiaireservice.command.aggregate;

import lombok.NoArgsConstructor;
import ma.enset.beneficiaireservice.common.BeneficiaireCreatedEvent;
import ma.enset.beneficiaireservice.common.CreateBeneficiaireCommand;
import ma.enset.beneficiaireservice.enums.TypeBeneficiaire;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@NoArgsConstructor
public class BeneficiaireAggregate {

    @AggregateIdentifier
    private String id;
    private String nom;
    private String prenom;
    private String rib;
    private TypeBeneficiaire type;

    @CommandHandler
    public BeneficiaireAggregate(CreateBeneficiaireCommand command) {
        if (command.getNom() == null || command.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom du bénéficiaire est obligatoire.");
        }
        if (command.getPrenom() == null || command.getPrenom().isBlank()) {
            throw new IllegalArgumentException("Le prénom du bénéficiaire est obligatoire.");
        }
        if (command.getType() == null) {
            throw new IllegalArgumentException("Le type du bénéficiaire est obligatoire.");
        }
        if (!isValidRib(command.getRib())) {
            throw new IllegalArgumentException("RIB invalide : doit contenir 24 chiffres et être accepté par le service de validation.");
        }

        AggregateLifecycle.apply(new BeneficiaireCreatedEvent(
                command.getId(),
                command.getNom(),
                command.getPrenom(),
                command.getRib(),
                command.getType()
        ));
    }

    @EventSourcingHandler
    public void on(BeneficiaireCreatedEvent event) {
        this.id = event.getId();
        this.nom = event.getNom();
        this.prenom = event.getPrenom();
        this.rib = event.getRib();
        this.type = event.getType();
    }

    private boolean isValidRib(String rib) {
        // Simulation de l'appel REST externe de validation du RIB (24 chiffres au Maroc)
        if (rib == null || !rib.matches("\\d{24}")) {
            return false;
        }
        // Simulation d'un RIB rejeté par le service externe
        return !rib.startsWith("0000");
    }
}
