package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.enums;

/**
 * Trading status indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Accepting Orders For Queuing
     */
    ACCEPTING_ORDERS_FOR_QUEUING('A'),

    /**
     * Halted Full
     */
    HALTED_FULL('F'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Delayed Closing
     */
    DELAYED_CLOSING('M'),

    /**
     * Pre Close
     */
    PRE_CLOSE('O'),

    /**
     * Post Close
     */
    POST_CLOSE('P'),

    /**
     * Quote Only
     */
    QUOTE_ONLY('Q'),

    /**
     * Exchange Specific Suspension
     */
    EXCHANGE_SPECIFIC_SUSPENSION('S'),

    /**
     * Trading
     */
    TRADING('T'),

    /**
     * Extended Trading
     */
    EXTENDED_TRADING('X');

    private static final TradingStatus[] BY_WIRE = new TradingStatus[256];

    static {
        for (TradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingStatus(char wire) {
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
    public static TradingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
