package net.sdia.transactionsservice.command.commands;

import net.sdia.transactionsservice.common.enums.TransactionStatus;
import net.sdia.transactionsservice.common.enums.TransactionType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.Instant;

public record CreateTransactionCommand(
        @TargetAggregateIdentifier
        String id,
        String beneficiaryId,
        String reciever_rib,
        double amount,
        Instant timestamp,
        TransactionStatus status,
        TransactionType type
) {
}
