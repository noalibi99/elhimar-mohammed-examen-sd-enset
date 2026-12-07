package ma.enset.virementservice.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.virementservice.enums.TypeVirement;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateVirementCommand {
    @TargetAggregateIdentifier
    private String id;
    private String beneficiaireId;
    private String ribSource;
    private double montant;
    private String description;
    private TypeVirement type;
}
