package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Type of Order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderType {

    /**
     * Market Order
     */
    MARKET_ORDER('1'),

    /**
     * Limit Order
     */
    LIMIT_ORDER('2'),

    /**
     * Market To Limit Order
     */
    MARKET_TO_LIMIT_ORDER('K'),

    /**
     * Peg Order
     */
    PEG_ORDER('P');

    private static final OrderType[] BY_WIRE = new OrderType[256];

    static {
        for (OrderType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderType(char wire) {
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
    public static OrderType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
