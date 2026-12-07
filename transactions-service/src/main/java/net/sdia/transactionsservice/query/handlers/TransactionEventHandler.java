package net.sdia.transactionsservice.query.handlers;

import net.sdia.transactionsservice.command.events.TransactionCreatedEvent;
import net.sdia.transactionsservice.query.entities.Transaction;
import net.sdia.transactionsservice.query.repositories.TransactionRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
public class TransactionEventHandler {
    private final TransactionRepository repository;
    public TransactionEventHandler(TransactionRepository repository) { this.repository = repository; }

    @EventHandler
    public void on(TransactionCreatedEvent event) {
        var transaction = new Transaction();
        transaction.setId(event.id());
        transaction.setBeneficiaryId(event.beneficiaryId());
        transaction.setReciever_rib(event.reciever_rib());
        transaction.setAmount(event.amount());
        transaction.setType(event.type());
        repository.save(transaction);
    }
}