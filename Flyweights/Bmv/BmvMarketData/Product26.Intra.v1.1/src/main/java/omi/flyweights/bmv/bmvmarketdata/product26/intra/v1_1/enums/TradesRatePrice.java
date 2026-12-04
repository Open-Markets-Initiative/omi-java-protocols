package omi.flyweights.bmv.bmvmarketdata.product26.intra.v1_1.enums;

/**
 * T - Rate P - Price " "- By default
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradesRatePrice {

    /**
     * Rate
     */
    RATE('T'),

    /**
     * Price
     */
    PRICE('P'),

    /**
     * By Default
     */
    BY_DEFAULT(' ');

    private static final TradesRatePrice[] BY_WIRE = new TradesRatePrice[256];

    static {
        for (TradesRatePrice value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradesRatePrice(char wire) {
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
    public static TradesRatePrice get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
