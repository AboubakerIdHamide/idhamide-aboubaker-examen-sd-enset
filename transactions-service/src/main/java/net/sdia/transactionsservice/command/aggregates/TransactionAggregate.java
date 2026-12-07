package net.sdia.transactionsservice.command.aggregates;

import net.sdia.transactionsservice.command.commands.CreateTransactionCommand;
import net.sdia.transactionsservice.command.events.TransactionCreatedEvent;
import net.sdia.transactionsservice.common.enums.TransactionType;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class TransactionAggregate {

    @AggregateIdentifier
    private String id;
    private String beneficiaryId;
    private String reciever_rib;
    private double amount;
    private TransactionType type;

    public TransactionAggregate() {

    }

    @CommandHandler
    public TransactionAggregate(CreateTransactionCommand command) {
        if (command.amount() <= 100) {
            throw new IllegalArgumentException("Amount must be greater than 100");
        }
        if(!isBeneficiaryAccountBalanceSufficient(command.amount())) {
            throw new IllegalArgumentException("Insufficient balance in the beneficiary's account");
        }

        TransactionCreatedEvent event = new TransactionCreatedEvent(
                command.id(),
                command.beneficiaryId(),
                command.reciever_rib(),
                command.amount(),
                command.timestamp(),
                command.status(),
                command.type()
        );
        AggregateLifecycle.apply(event);
    }

    @EventSourcingHandler
    public void on(TransactionCreatedEvent event) {
        this.id = event.id();
        this.beneficiaryId = event.beneficiaryId();
        this.reciever_rib = event.reciever_rib();
        this.amount = event.amount();
        this.type = event.type();
    }

    public boolean isBeneficiaryAccountBalanceSufficient(double amount) {
        return amount <= 1000; // Example threshold
    }
}