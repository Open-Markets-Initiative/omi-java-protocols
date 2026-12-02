package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * Type of on-market crossing
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OnMarketCrossType {

    /**
     * Trade Was The Result Of A Broker Preferenced Crossing
     */
    TRADE_WAS_THE_RESULT_OF_A_BROKER_PREFERENCED_CROSSING('B'),

    /**
     * NULL (0x00), other
     */
    OTHER('0');

    private static final OnMarketCrossType[] BY_WIRE = new OnMarketCrossType[256];

    static {
        for (OnMarketCrossType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OnMarketCrossType(char wire) {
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
    public static OnMarketCrossType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
