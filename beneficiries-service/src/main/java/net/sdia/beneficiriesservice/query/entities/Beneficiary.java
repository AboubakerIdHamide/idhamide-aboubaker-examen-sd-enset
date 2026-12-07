package net.sdia.beneficiriesservice.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.*;
import net.sdia.beneficiriesservice.common.enums.BenificiaryType;

@Entity @Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Beneficiary {
    @Id
    private String id;
    private String name;
    private String rib;

    @Enumerated(EnumType.STRING)
    private BenificiaryType type;
}
