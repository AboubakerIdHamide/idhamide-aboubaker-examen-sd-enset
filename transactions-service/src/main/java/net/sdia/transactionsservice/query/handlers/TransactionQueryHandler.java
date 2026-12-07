package net.sdia.transactionsservice.query.handlers;

import net.sdia.transactionsservice.query.entities.Transaction;
import net.sdia.transactionsservice.query.queries.GetTransactionById;
import net.sdia.transactionsservice.query.repositories.TransactionRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

@Service
public class TransactionQueryHandler {
    private final TransactionRepository repository;
    public TransactionQueryHandler(TransactionRepository repository) { this.repository = repository; }

    @QueryHandler
    public Transaction on(GetTransactionById query) {
        return repository.findById(query.id()).orElse(null);
    }
}