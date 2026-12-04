package omi.flyweights.euronext.optiq.streampro.sbe.v6_67.enums;

/**
 * marketModel
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketModel {

    /**
     * Order_Driven
     */
    ORDER_DRIVEN((short) 1),

    /**
     * Quote_Driven
     */
    QUOTE_DRIVEN((short) 2),

    /**
     * IPO
     */
    IPO((short) 3),

    /**
     * Primary_Market
     */
    PRIMARY_MARKET((short) 4),

    /**
     * RFQ
     */
    RFQ((short) 5),

    /**
     * Conditional_Uncrossing
     */
    CONDITIONAL_UNCROSSING((short) 6),

    /**
     * Order_Driven_Auction
     */
    ORDER_DRIVEN_AUCTION((short) 8),

    /**
     * marketModel
     */
    NO_VALUE((short) 255);

    private static final MarketModel[] BY_WIRE = new MarketModel[256];

    static {
        for (MarketModel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MarketModel(short wire) {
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
    public static MarketModel get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
