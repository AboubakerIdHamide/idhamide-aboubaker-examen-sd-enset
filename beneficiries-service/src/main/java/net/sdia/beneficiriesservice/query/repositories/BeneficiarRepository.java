package net.sdia.beneficiriesservice.query.repositories;

import net.sdia.beneficiriesservice.query.entities.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiarRepository extends JpaRepository<Beneficiary, String> {
}
