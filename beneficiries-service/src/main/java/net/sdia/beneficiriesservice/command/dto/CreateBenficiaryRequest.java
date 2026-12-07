package net.sdia.beneficiriesservice.command.dto;

import net.sdia.beneficiriesservice.common.enums.BenificiaryType;

public record CreateBenficiaryRequest(
        String id,
        String name,
        String rib,
        BenificiaryType type
) {
}
