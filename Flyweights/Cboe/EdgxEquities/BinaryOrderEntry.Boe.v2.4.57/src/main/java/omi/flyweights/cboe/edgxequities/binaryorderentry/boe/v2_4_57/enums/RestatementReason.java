package omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_57.enums;

/**
 * The reason for this Order Restated message. C=Cboe Market Close (CMC) L=Reload P=Peg or Price Sliding Reprice Q=Liquidity Updated R=Reroute S=Reduction of OrderQty due to SWP W=Wash or MTP Decrement Cboe reserves the right to add new values as necessary without prior notice.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestatementReason {

    /**
     * Cboe Market Close (CMC)
     */
    CBOE_MARKET_CLOSE('C'),

    /**
     * Reload
     */
    RELOAD('L'),

    /**
     * Peg or Price Sliding Reprice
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
     * Reduction of OrderQty due to SWP
     */
    REDUCTION_OF_ORDER_QTY_DUE_TO_SWP('S'),

    /**
     * Wash or MTP Decrement Cboe reserves the right to add new values as necessary without prior notice.
     */
    WASH_OR_MTP_DECREMENT('W');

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
