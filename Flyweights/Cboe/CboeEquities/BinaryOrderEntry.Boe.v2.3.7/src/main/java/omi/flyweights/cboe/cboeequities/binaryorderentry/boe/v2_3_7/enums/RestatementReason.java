package omi.flyweights.cboe.cboeequities.binaryorderentry.boe.v2_3_7.enums;

/**
 * The reason for this Order Restated message.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestatementReason {

    /**
     * Cboe Market Close
     */
    CBOE_MARKET_CLOSE('C'),

    /**
     * Reload
     */
    RELOAD('L'),

    /**
     * Peg Or Price Sliding Reprice
     */
    PEG_OR_PRICE_SLIDING_REPRICE('P'),

    /**
     * Liquidity Updated
     */
    LIQUIDITY_UPDATED('Q'),

    /**
     * Reroute
     */
    REROUTE('R'),

    /**
     * Reduction Of Quantity
     */
    REDUCTION_OF_QUANTITY('S'),

    /**
     * Wash
     */
    WASH('W');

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
