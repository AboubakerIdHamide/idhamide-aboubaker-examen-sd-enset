package net.sdia.beneficiriesservice.command.controllers;


import net.sdia.beneficiriesservice.command.commands.CreateBeneficiaryCommand;
import net.sdia.beneficiriesservice.command.dto.CreateBenficiaryRequest;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/command/beneficiaries")
public class BeneficiariesController {
    private final CommandGateway gateway;
    public BeneficiariesController(CommandGateway gateway) { this.gateway = gateway; }

    @PostMapping
    public CompletableFuture<String> create(@RequestBody CreateBenficiaryRequest request) {
        String id = UUID.randomUUID().toString();
        return gateway.send(new CreateBeneficiaryCommand(
                id, request.name(), request.rib(), request.type()))
                .thenApply(ignored -> id);
    }
}