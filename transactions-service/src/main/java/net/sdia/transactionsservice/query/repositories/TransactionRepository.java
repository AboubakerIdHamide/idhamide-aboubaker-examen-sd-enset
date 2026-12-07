package net.sdia.transactionsservice.query.repositories;


import net.sdia.transactionsservice.query.entities.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, String> {
}
