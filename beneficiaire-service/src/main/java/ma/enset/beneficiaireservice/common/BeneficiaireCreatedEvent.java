package ma.enset.beneficiaireservice.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.beneficiaireservice.enums.TypeBeneficiaire;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BeneficiaireCreatedEvent {
    private String id;
    private String nom;
    private String prenom;
    private String rib;
    private TypeBeneficiaire type;
}
