package omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums;

/**
 * Specify the order classification
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderClassification {

    /**
     * Non Low Latency Trading Auto
     */
    NON_LOW_LATENCY_TRADING_AUTO('1'),

    /**
     * Non Low Latency Trading Manual
     */
    NON_LOW_LATENCY_TRADING_MANUAL('2'),

    /**
     * Market Making Strategy
     */
    MARKET_MAKING_STRATEGY('3'),

    /**
     * Arbitrage Strategy
     */
    ARBITRAGE_STRATEGY('4'),

    /**
     * Directional Strategy
     */
    DIRECTIONAL_STRATEGY('5'),

    /**
     * Other Strategy
     */
    OTHER_STRATEGY('6'),

    /**
     * NULL (0x00), not specified
     */
    NOT_SPECIFIED('0');

    private static final OrderClassification[] BY_WIRE = new OrderClassification[256];

    static {
        for (OrderClassification value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderClassification(char wire) {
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
    public static OrderClassification get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
