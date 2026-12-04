package omi.flyweights.memx.memxequities.memo.sbe.v1_10.enums;

/**
 * Indicator denoting whether the referenced order removed liquidity from or added MEMO SBE v1.12 COPYRIGHT MEMX LLC 2023. ALL RIGHTS RESERVED. 37 Field Offset Length Type Tag Ref Num Req'd Description liquidity to the MEMX book.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LastLiquidityInd {

    /**
     * AddDisplayed
     */
    ADD_DISPLAYED((short) 1),

    /**
     * Removed
     */
    REMOVED((short) 2),

    /**
     * Routed
     */
    ROUTED((short) 3),

    /**
     * Cross
     */
    CROSS((short) 4),

    /**
     * AddHidden
     */
    ADD_HIDDEN((short) 51),

    /**
     * AddMidpointPeg
     */
    ADD_MIDPOINT_PEG((short) 52),

    /**
     * AddDisplayedNbboImprove
     */
    ADD_DISPLAYED_NBBO_IMPROVE((short) 53),

    /**
     * AddDisplayedNbboJoin
     */
    ADD_DISPLAYED_NBBO_JOIN((short) 54),

    /**
     * ImmediateMidpointRemoveOnEntry
     */
    IMMEDIATE_MIDPOINT_REMOVE_ON_ENTRY((short) 61),

    /**
     * AddDisplayedPriceImprovement
     */
    ADD_DISPLAYED_PRICE_IMPROVEMENT((short) 62),

    /**
     * AddHiddenPriceImprovement
     */
    ADD_HIDDEN_PRICE_IMPROVEMENT((short) 63),

    /**
     * RetailAddDisplayed
     */
    RETAIL_ADD_DISPLAYED((short) 101),

    /**
     * RetailRemoved
     */
    RETAIL_REMOVED((short) 102),

    /**
     * RetailRouted
     */
    RETAIL_ROUTED((short) 103),

    /**
     * RetailCross
     */
    RETAIL_CROSS((short) 104),

    /**
     * RetailAddHidden
     */
    RETAIL_ADD_HIDDEN((short) 151),

    /**
     * RetailAddMidpointPeg
     */
    RETAIL_ADD_MIDPOINT_PEG((short) 152),

    /**
     * RetailAddDisplayedNbboImprove
     */
    RETAIL_ADD_DISPLAYED_NBBO_IMPROVE((short) 153),

    /**
     * RetailAddDisplayedNbboJoin
     */
    RETAIL_ADD_DISPLAYED_NBBO_JOIN((short) 154),

    /**
     * RetailRemovedOnEntry
     */
    RETAIL_REMOVED_ON_ENTRY((short) 160),

    /**
     * RetailImmediateMidpointRemoveOnEntry
     */
    RETAIL_IMMEDIATE_MIDPOINT_REMOVE_ON_ENTRY((short) 161),

    /**
     * RetailAddDisplayedPriceImprovement
     */
    RETAIL_ADD_DISPLAYED_PRICE_IMPROVEMENT((short) 162),

    /**
     * RetailAddHiddenPriceImprovement
     */
    RETAIL_ADD_HIDDEN_PRICE_IMPROVEMENT((short) 163),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255);

    private static final LastLiquidityInd[] BY_WIRE = new LastLiquidityInd[256];

    static {
        for (LastLiquidityInd value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LastLiquidityInd(short wire) {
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
    public static LastLiquidityInd get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
