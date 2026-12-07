package ma.enset.virementservice.query.controller;

import lombok.RequiredArgsConstructor;
import ma.enset.virementservice.common.GetAllVirementsQuery;
import ma.enset.virementservice.common.GetVirementByIdQuery;
import ma.enset.virementservice.common.GetVirementsByBeneficiaireQuery;
import ma.enset.virementservice.query.entity.Virement;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/virements/queries")
@RequiredArgsConstructor
public class VirementQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public List<Virement> getAllVirements() {
        return queryGateway.query(
                new GetAllVirementsQuery(),
                ResponseTypes.multipleInstancesOf(Virement.class)
        ).join();
    }

    @GetMapping("/{id}")
    public Virement getVirementById(@PathVariable String id) {
        return queryGateway.query(
                new GetVirementByIdQuery(id),
                ResponseTypes.instanceOf(Virement.class)
        ).join();
    }

    @GetMapping("/beneficiaire/{beneficiaireId}")
    public List<Virement> getVirementsByBeneficiaire(@PathVariable String beneficiaireId) {
        return queryGateway.query(
                new GetVirementsByBeneficiaireQuery(beneficiaireId),
                ResponseTypes.multipleInstancesOf(Virement.class)
        ).join();
    }
}
