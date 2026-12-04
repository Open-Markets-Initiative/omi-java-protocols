package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * Identifies the type or role of the PartyID (448) specified. MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 14 3.3.7 Execution Allocations Group (Repeating Group 124) The Execution Allocations Group repeating group allows for identification of the original Exchange Trade that post trade allocations are occurring on. Though this is denoted as a repeating group, at the current time, this group will always contain a single entry. This group is always preceded by RepeatingGroupDimensions field that denotes the length of this group and the number of the items in the group in the message. (Always set to 1) Field Offset Length Type Tag Ref Num Req'd Description
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PartyRole {

    /**
     * ExecutingFirmId
     */
    EXECUTING_FIRM_ID((short) 1, "ExecutingFirmId"),

    /**
     * ActionableIdentifier
     */
    ACTIONABLE_IDENTIFIER((short) 3, "ActionableIdentifier"),

    /**
     * ClearingFirm
     */
    CLEARING_FIRM((short) 4, "ClearingFirm"),

    /**
     * GiveUpClearingFirm
     */
    GIVE_UP_CLEARING_FIRM((short) 14, "GiveUpClearingFirm"),

    /**
     * ContraEFID
     */
    CONTRA_EFID((short) 17, "ContraEFID"),

    /**
     * ContraClearingFirm
     */
    CONTRA_CLEARING_FIRM((short) 18, "ContraClearingFirm"),

    /**
     * OptionalOCCData
     */
    OPTIONAL_OCC_DATA((short) 24, "OptionalOCCData"),

    /**
     * ContraMMSubAccount
     */
    CONTRA_MM_SUB_ACCOUNT((short) 37, "ContraMMSubAccount"),

    /**
     * CMTA
     */
    CMTA((short) 40, "CMTA"),

    /**
     * ContraCMTA
     */
    CONTRA_CMTA((short) 41, "ContraCMTA"),

    /**
     * AcceptableCounterparty
     */
    ACCEPTABLE_COUNTERPARTY((short) 56, "AcceptableCounterparty"),

    /**
     * MarketMakerSubAccount
     */
    MARKET_MAKER_SUB_ACCOUNT((short) 66, "MarketMakerSubAccount");

    private final short wire;

    private final String description;

    PartyRole(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<PartyRole> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(EXECUTING_FIRM_ID);
            case 3 -> Optional.of(ACTIONABLE_IDENTIFIER);
            case 4 -> Optional.of(CLEARING_FIRM);
            case 14 -> Optional.of(GIVE_UP_CLEARING_FIRM);
            case 17 -> Optional.of(CONTRA_EFID);
            case 18 -> Optional.of(CONTRA_CLEARING_FIRM);
            case 24 -> Optional.of(OPTIONAL_OCC_DATA);
            case 37 -> Optional.of(CONTRA_MM_SUB_ACCOUNT);
            case 40 -> Optional.of(CMTA);
            case 41 -> Optional.of(CONTRA_CMTA);
            case 56 -> Optional.of(ACCEPTABLE_COUNTERPARTY);
            case 66 -> Optional.of(MARKET_MAKER_SUB_ACCOUNT);
            default -> Optional.empty();
        };
    }
}
