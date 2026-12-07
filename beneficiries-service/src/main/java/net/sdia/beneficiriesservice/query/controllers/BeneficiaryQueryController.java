package net.sdia.beneficiriesservice.query.controllers;


import net.sdia.beneficiriesservice.query.entities.Beneficiary;
import net.sdia.beneficiriesservice.query.queries.GetBeneficiaryById;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.concurrent.CompletableFuture;


@RestController
@RequestMapping("/query/beneficiaries")
public class BeneficiaryQueryController {
    private final QueryGateway gateway;
    public BeneficiaryQueryController(QueryGateway gateway) { this.gateway = gateway; }

    @GetMapping("/{id}")
    public CompletableFuture<Beneficiary> get(@PathVariable String id) {
        return gateway.query(new GetBeneficiaryById(id), ResponseTypes.instanceOf(Beneficiary.class));
    }
}