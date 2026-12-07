package net.sdia.beneficiriesservice.command.commands;

import net.sdia.beneficiriesservice.common.enums.BenificiaryType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateBeneficiaryCommand(
        @TargetAggregateIdentifier String id,
        String name,
        String rib,
        BenificiaryType type
) {
}
