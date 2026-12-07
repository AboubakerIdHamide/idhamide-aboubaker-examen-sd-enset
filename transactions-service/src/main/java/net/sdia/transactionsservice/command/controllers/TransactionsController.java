package net.sdia.transactionsservice.command.controllers;



import net.sdia.transactionsservice.command.commands.CreateTransactionCommand;
import net.sdia.transactionsservice.command.dto.CreateTransactionRequest;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/command/transactions")
public class TransactionsController {
    private final CommandGateway gateway;
    public TransactionsController(CommandGateway gateway) { this.gateway = gateway; }

    @PostMapping
    public CompletableFuture<String> create(@RequestBody CreateTransactionRequest request) {
        String id = UUID.randomUUID().toString();
        return gateway.send(new CreateTransactionCommand(
                id,
                request.beneficiaryId(),
                request.reciever_rib(),
                request.amount(),
                request.timestamp(),
                request.status(),
                request.type()
                ))
                .thenApply(ignored -> id);
    }
}