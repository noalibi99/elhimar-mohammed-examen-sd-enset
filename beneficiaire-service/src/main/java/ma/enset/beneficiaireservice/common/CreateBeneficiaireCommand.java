package ma.enset.beneficiaireservice.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.beneficiaireservice.enums.TypeBeneficiaire;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateBeneficiaireCommand {
    @TargetAggregateIdentifier
    private String id;
    private String nom;
    private String prenom;
    private String rib;
    private TypeBeneficiaire type;
}
