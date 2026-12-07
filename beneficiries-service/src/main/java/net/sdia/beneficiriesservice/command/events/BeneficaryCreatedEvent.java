package net.sdia.beneficiriesservice.command.events;

import net.sdia.beneficiriesservice.common.enums.BenificiaryType;

public record BeneficaryCreatedEvent(
        String id,
        String name,
        String rib,
        BenificiaryType type
) {
}
