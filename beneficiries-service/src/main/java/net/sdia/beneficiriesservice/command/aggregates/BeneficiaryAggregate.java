package net.sdia.beneficiriesservice.command.aggregates;

import net.sdia.beneficiriesservice.command.commands.CreateBeneficiaryCommand;
import net.sdia.beneficiriesservice.command.events.BeneficaryCreatedEvent;
import net.sdia.beneficiriesservice.common.enums.BenificiaryType;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class BeneficiaryAggregate {
    @AggregateIdentifier
    private String id;
    private String name;
    private String rib;
    private BenificiaryType type;

    protected BeneficiaryAggregate() {}

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {
        if (command.name() == null || command.name().isBlank())
            throw new IllegalArgumentException("Name is required");
        if (!verifyRIB(command.rib()))
            throw new IllegalArgumentException("RIB is Invalid");
        AggregateLifecycle.apply(new BeneficaryCreatedEvent(
                command.id(),
                command.name(),
                command.rib(),
                command.type()
        ));
    }

    @EventSourcingHandler
    public void on(BeneficaryCreatedEvent event) {
        id = event.id();
        name = event.name();
        rib = event.rib();
        type = event.type();
    }


    private boolean verifyRIB(String rib) {
        if (rib == null || rib.isBlank()) {
            return false;
        }
        return true;
    }
}