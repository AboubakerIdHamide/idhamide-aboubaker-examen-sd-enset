package net.sdia.beneficiriesservice.query.handlers;

import net.sdia.beneficiriesservice.command.events.BeneficaryCreatedEvent;
import net.sdia.beneficiriesservice.query.entities.Beneficiary;
import net.sdia.beneficiriesservice.query.repositories.BeneficiarRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
public class BeneficiaryEventHandler {
    private final BeneficiarRepository repository;
    public BeneficiaryEventHandler(BeneficiarRepository repository) { this.repository = repository; }

    @EventHandler
    public void on(BeneficaryCreatedEvent event) {
        repository.save(
                Beneficiary.builder()
                        .id(event.id())
                        .name(event.name())
                        .rib(event.rib())
                        .type(event.type())
                        .build());
    }
}