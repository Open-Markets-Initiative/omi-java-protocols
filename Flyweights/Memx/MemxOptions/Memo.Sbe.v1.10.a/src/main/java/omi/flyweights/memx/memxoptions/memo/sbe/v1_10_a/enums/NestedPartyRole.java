package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * Identifies the type or role of the NestedPartyID (524) specified. 3.3.9 Request Allocations Group (Repeating Group 78) The Request Allocations Group repeating group allows for multiple allocations to be supplied in a post-trade request message. MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 15 This group is always preceded by RepeatingGroupDimensions field that denotes the length of this group and the number of the items in the group in the message. Field Offset Length Type Tag Ref Num Req'd Description
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NestedPartyRole {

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

    private static final NestedPartyRole[] BY_WIRE = new NestedPartyRole[256];

    static {
        for (NestedPartyRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    NestedPartyRole(short wire) {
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
    public static NestedPartyRole get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
