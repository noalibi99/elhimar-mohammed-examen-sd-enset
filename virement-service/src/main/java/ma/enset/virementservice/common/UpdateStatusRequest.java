package ma.enset.virementservice.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.virementservice.enums.StatutVirement;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateStatusRequest {
    private StatutVirement statut;
}
