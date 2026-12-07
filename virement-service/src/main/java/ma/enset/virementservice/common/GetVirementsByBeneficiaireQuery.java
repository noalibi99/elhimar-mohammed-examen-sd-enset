package ma.enset.virementservice.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetVirementsByBeneficiaireQuery {
    private String beneficiaireId;
}
