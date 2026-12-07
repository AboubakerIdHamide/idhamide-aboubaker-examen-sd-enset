package net.sdia.transactionsservice.command.dto;

import net.sdia.transactionsservice.common.enums.TransactionStatus;
import net.sdia.transactionsservice.common.enums.TransactionType;

import java.time.Instant;

public record CreateTransactionRequest(
        String id,
        String beneficiaryId,
        String reciever_rib,
        double amount,
        Instant timestamp,
        TransactionStatus status,
        TransactionType type
) {
}
