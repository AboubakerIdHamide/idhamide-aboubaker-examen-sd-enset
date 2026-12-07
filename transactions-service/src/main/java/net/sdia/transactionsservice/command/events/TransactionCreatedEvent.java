package net.sdia.transactionsservice.command.events;


import net.sdia.transactionsservice.common.enums.TransactionStatus;
import net.sdia.transactionsservice.common.enums.TransactionType;

import java.time.Instant;

public record TransactionCreatedEvent(
        String id,
        String beneficiaryId,
        String reciever_rib,
        double amount,
        Instant timestamp,
        TransactionStatus status,
        TransactionType type
) {
}
