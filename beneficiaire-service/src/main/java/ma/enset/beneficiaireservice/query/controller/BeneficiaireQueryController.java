package ma.enset.beneficiaireservice.query.controller;

import lombok.RequiredArgsConstructor;
import ma.enset.beneficiaireservice.common.GetAllBeneficiairesQuery;
import ma.enset.beneficiaireservice.common.GetBeneficiaireByIdQuery;
import ma.enset.beneficiaireservice.query.entity.Beneficiaire;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beneficiaires/queries")
@RequiredArgsConstructor
public class BeneficiaireQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public List<Beneficiaire> getAllBeneficiaires() {
        return queryGateway.query(
                new GetAllBeneficiairesQuery(),
                ResponseTypes.multipleInstancesOf(Beneficiaire.class)
        ).join();
    }

    @GetMapping("/{id}")
    public Beneficiaire getBeneficiaireById(@PathVariable String id) {
        return queryGateway.query(
                new GetBeneficiaireByIdQuery(id),
                ResponseTypes.instanceOf(Beneficiaire.class)
        ).join();
    }
}
