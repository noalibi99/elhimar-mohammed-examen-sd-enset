package ma.enset.virementservice.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.virementservice.enums.TypeVirement;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateVirementRequest {
    private String beneficiaireId;
    private String ribSource;
    private double montant;
    private String description;
    private TypeVirement type;
}
