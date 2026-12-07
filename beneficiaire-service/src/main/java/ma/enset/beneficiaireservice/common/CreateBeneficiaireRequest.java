package ma.enset.beneficiaireservice.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.beneficiaireservice.enums.TypeBeneficiaire;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateBeneficiaireRequest {
    private String nom;
    private String prenom;
    private String rib;
    private TypeBeneficiaire type;
}
