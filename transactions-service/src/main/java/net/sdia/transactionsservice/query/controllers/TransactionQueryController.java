package net.sdia.transactionsservice.query.controllers;


import net.sdia.transactionsservice.query.entities.Transaction;
import net.sdia.transactionsservice.query.queries.GetTransactionById;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.concurrent.CompletableFuture;


@RestController
@RequestMapping("/query/transactions")
public class TransactionQueryController {
    private final QueryGateway gateway;
    public TransactionQueryController(QueryGateway gateway) { this.gateway = gateway; }

    @GetMapping("/{id}")
    public CompletableFuture<Transaction> get(@PathVariable String id) {
        return gateway.query(new GetTransactionById(id), ResponseTypes.instanceOf(Transaction.class));
    }
}