package net.sdia.beneficiriesservice.query.handlers;


import net.sdia.beneficiriesservice.query.entities.Beneficiary;
import net.sdia.beneficiriesservice.query.queries.GetBeneficiaryById;
import net.sdia.beneficiriesservice.query.repositories.BeneficiarRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

@Service
public class BeneficiaryQueryHandler {
    private final BeneficiarRepository repository;
    public BeneficiaryQueryHandler(BeneficiarRepository repository) { this.repository = repository; }

    @QueryHandler
    public Beneficiary on(GetBeneficiaryById query) {
        return repository.findById(query.id()).orElse(null);
    }
}