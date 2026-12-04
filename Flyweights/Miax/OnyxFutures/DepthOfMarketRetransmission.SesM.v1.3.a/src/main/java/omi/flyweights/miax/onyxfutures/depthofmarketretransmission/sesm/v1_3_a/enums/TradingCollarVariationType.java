package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums;

/**
 * Defines the TradingCollarVariationType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingCollarVariationType {

    /**
     * Product Dollar Collar Value
     */
    PRODUCT_DOLLAR_COLLAR_VALUE('D'),

    /**
     * Product Collar Percentage Value
     */
    PRODUCT_COLLAR_PERCENTAGE_VALUE('P'),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('N');

    private static final TradingCollarVariationType[] BY_WIRE = new TradingCollarVariationType[256];

    static {
        for (TradingCollarVariationType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingCollarVariationType(char wire) {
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
    public static TradingCollarVariationType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
