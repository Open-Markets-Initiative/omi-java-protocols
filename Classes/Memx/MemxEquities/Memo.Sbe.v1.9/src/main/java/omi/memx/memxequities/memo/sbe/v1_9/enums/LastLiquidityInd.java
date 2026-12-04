package omi.memx.memxequities.memo.sbe.v1_9.enums;

import java.util.Optional;

/**
 * Indicator denoting whether the referenced order removed liquidity from or added MEMO SBE v1.12 COPYRIGHT MEMX LLC 2023. ALL RIGHTS RESERVED. 37 Field Offset Length Type Tag Ref Num Req'd Description liquidity to the MEMX book.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LastLiquidityInd {

    /**
     * AddDisplayed
     */
    ADD_DISPLAYED((short) 1, "AddDisplayed"),

    /**
     * Removed
     */
    REMOVED((short) 2, "Removed"),

    /**
     * Routed
     */
    ROUTED((short) 3, "Routed"),

    /**
     * Cross
     */
    CROSS((short) 4, "Cross"),

    /**
     * AddHidden
     */
    ADD_HIDDEN((short) 5, "AddHidden"),

    /**
     * AddMidpointPeg
     */
    ADD_MIDPOINT_PEG((short) 6, "AddMidpointPeg"),

    /**
     * AddDisplayedNbboImprove
     */
    ADD_DISPLAYED_NBBO_IMPROVE((short) 7, "AddDisplayedNbboImprove"),

    /**
     * AddDisplayedNbboJoin
     */
    ADD_DISPLAYED_NBBO_JOIN((short) 8, "AddDisplayedNbboJoin"),

    /**
     * RetailAddDisplayed
     */
    RETAIL_ADD_DISPLAYED((short) 101, "RetailAddDisplayed"),

    /**
     * RetailRemoved
     */
    RETAIL_REMOVED((short) 102, "RetailRemoved"),

    /**
     * RetailRouted
     */
    RETAIL_ROUTED((short) 103, "RetailRouted"),

    /**
     * RetailCross
     */
    RETAIL_CROSS((short) 104, "RetailCross"),

    /**
     * RetailAddHidden
     */
    RETAIL_ADD_HIDDEN((short) 105, "RetailAddHidden"),

    /**
     * RetailAddMidpointPeg
     */
    RETAIL_ADD_MIDPOINT_PEG((short) 106, "RetailAddMidpointPeg"),

    /**
     * RetailAddDisplayedNbboImprove
     */
    RETAIL_ADD_DISPLAYED_NBBO_IMPROVE((short) 107, "RetailAddDisplayedNbboImprove"),

    /**
     * RetailAddDisplayedNbboJoin
     */
    RETAIL_ADD_DISPLAYED_NBBO_JOIN((short) 108, "RetailAddDisplayedNbboJoin"),

    /**
     * RetailRemovedOnEntry
     */
    RETAIL_REMOVED_ON_ENTRY((short) 109, "RetailRemovedOnEntry"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue");

    private final short wire;

    private final String description;

    LastLiquidityInd(short wire, String description) {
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
    public static Optional<LastLiquidityInd> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(ADD_DISPLAYED);
            case 2 -> Optional.of(REMOVED);
            case 3 -> Optional.of(ROUTED);
            case 4 -> Optional.of(CROSS);
            case 5 -> Optional.of(ADD_HIDDEN);
            case 6 -> Optional.of(ADD_MIDPOINT_PEG);
            case 7 -> Optional.of(ADD_DISPLAYED_NBBO_IMPROVE);
            case 8 -> Optional.of(ADD_DISPLAYED_NBBO_JOIN);
            case 101 -> Optional.of(RETAIL_ADD_DISPLAYED);
            case 102 -> Optional.of(RETAIL_REMOVED);
            case 103 -> Optional.of(RETAIL_ROUTED);
            case 104 -> Optional.of(RETAIL_CROSS);
            case 105 -> Optional.of(RETAIL_ADD_HIDDEN);
            case 106 -> Optional.of(RETAIL_ADD_MIDPOINT_PEG);
            case 107 -> Optional.of(RETAIL_ADD_DISPLAYED_NBBO_IMPROVE);
            case 108 -> Optional.of(RETAIL_ADD_DISPLAYED_NBBO_JOIN);
            case 109 -> Optional.of(RETAIL_REMOVED_ON_ENTRY);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
