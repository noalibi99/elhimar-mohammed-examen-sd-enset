package ma.enset.beneficiaireservice.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetBeneficiaireByIdQuery {
    private String id;
}
