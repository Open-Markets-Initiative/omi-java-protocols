package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_63.enums;

/**
 * quoteUpdateType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteUpdateType {

    /**
     * Best_Bid
     */
    BEST_BID((short) 1),

    /**
     * Best_Offer
     */
    BEST_OFFER((short) 2),

    /**
     * Cancel_Bid
     */
    CANCEL_BID((short) 5),

    /**
     * Cancel_Offer
     */
    CANCEL_OFFER((short) 6);

    private static final QuoteUpdateType[] BY_WIRE = new QuoteUpdateType[256];

    static {
        for (QuoteUpdateType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteUpdateType(short wire) {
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
    public static QuoteUpdateType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
