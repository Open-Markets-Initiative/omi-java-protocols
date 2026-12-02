package omi.flyweights.jnx.jnxequities.pts.ouch.v1_11.enums;

/**
 * High-frequency trading order classification
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderClassification {

    /**
     * Non Hft
     */
    NON_HFT('1'),

    /**
     * Hft Market Making Strategy
     */
    HFT_MARKET_MAKING_STRATEGY('3'),

    /**
     * Hft Arbitrage Strategy
     */
    HFT_ARBITRAGE_STRATEGY('4'),

    /**
     * Hft Directional Strategy
     */
    HFT_DIRECTIONAL_STRATEGY('5'),

    /**
     * Hft Other Strategy
     */
    HFT_OTHER_STRATEGY('6');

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
