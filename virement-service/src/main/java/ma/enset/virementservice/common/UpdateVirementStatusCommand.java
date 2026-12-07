package ma.enset.virementservice.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.virementservice.enums.StatutVirement;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateVirementStatusCommand {
    @TargetAggregateIdentifier
    private String id;
    private StatutVirement statut;
}
