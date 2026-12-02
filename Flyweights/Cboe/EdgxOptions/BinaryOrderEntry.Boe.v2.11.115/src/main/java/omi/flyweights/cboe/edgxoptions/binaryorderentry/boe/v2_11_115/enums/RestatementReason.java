package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * The reason for this Order Restated message. E=Reduction of OrdQty due to Equity Leg Reject (C1 only) F=Represented on Floor(C1 only) L=Reload P=Price Sliding Reprice Q=Liquidity Updated R=Reroute S=Ship and Post (SWP) W=Wash f=Unsolicited Floor Action(C1 only) Cboe reserves the right to add new values as necessary without prior notice.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestatementReason {

    /**
     * Reduction of OrdQty due to Equity Leg Reject (C only)
     */
    REDUCTION_OF_ORD_QTY_DUE_TO_EQUITY_LEG_REJECT('E'),

    /**
     * Represented on Floor(C1 only)
     */
    REPRESENTED_ON_FLOOR('F'),

    /**
     * Reload
     */
    RELOAD('L'),

    /**
     * Price Sliding Reprice
     */
    PRICE_SLIDING_REPRICE('P'),

    /**
     * Liquidity Updated
     */
    LIQUIDITY_UPDATED('Q'),

    /**
     * Reroute
     */
    REROUTE('R'),

    /**
     * Ship and Post (SWP)
     */
    SHIP_AND_POST('S'),

    /**
     * Wash
     */
    WASH('W'),

    /**
     * Unsolicited Floor Action(C1 only) Cboe reserves the right to add new values as necessary without prior notice.
     */
    UNSOLICITED_FLOOR_ACTION('f');

    private static final RestatementReason[] BY_WIRE = new RestatementReason[256];

    static {
        for (RestatementReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RestatementReason(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RestatementReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
