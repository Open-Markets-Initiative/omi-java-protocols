package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * Identifies the type or role of the PartyID (448) specified. MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 14 3.3.7 Execution Allocations Group (Repeating Group 124) The Execution Allocations Group repeating group allows for identification of the original Exchange Trade that post trade allocations are occurring on. Though this is denoted as a repeating group, at the current time, this group will always contain a single entry. This group is always preceded by RepeatingGroupDimensions field that denotes the length of this group and the number of the items in the group in the message. (Always set to 1) Field Offset Length Type Tag Ref Num Req'd Description
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PartyRole {

    /**
     * ExecutingFirmId
     */
    EXECUTING_FIRM_ID((short) 1),

    /**
     * ActionableIdentifier
     */
    ACTIONABLE_IDENTIFIER((short) 3),

    /**
     * ClearingFirm
     */
    CLEARING_FIRM((short) 4),

    /**
     * GiveUpClearingFirm
     */
    GIVE_UP_CLEARING_FIRM((short) 14),

    /**
     * ContraEFID
     */
    CONTRA_EFID((short) 17),

    /**
     * ContraClearingFirm
     */
    CONTRA_CLEARING_FIRM((short) 18),

    /**
     * OptionalOCCData
     */
    OPTIONAL_OCC_DATA((short) 24),

    /**
     * ContraMMSubAccount
     */
    CONTRA_MM_SUB_ACCOUNT((short) 37),

    /**
     * CMTA
     */
    CMTA((short) 40),

    /**
     * ContraCMTA
     */
    CONTRA_CMTA((short) 41),

    /**
     * AcceptableCounterparty
     */
    ACCEPTABLE_COUNTERPARTY((short) 56),

    /**
     * MarketMakerSubAccount
     */
    MARKET_MAKER_SUB_ACCOUNT((short) 66);

    private static final PartyRole[] BY_WIRE = new PartyRole[256];

    static {
        for (PartyRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PartyRole(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PartyRole get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
