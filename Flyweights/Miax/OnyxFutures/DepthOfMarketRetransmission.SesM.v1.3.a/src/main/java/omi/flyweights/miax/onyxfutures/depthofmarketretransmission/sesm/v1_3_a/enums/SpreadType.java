package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums;

/**
 * Spread Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpreadType {

    /**
     * Standard Calendar Spread
     */
    STANDARD_CALENDAR_SPREAD('S'),

    /**
     * Equity Calendar Spread
     */
    EQUITY_CALENDAR_SPREAD('E'),

    /**
     * Butterfly Spread
     */
    BUTTERFLY_SPREAD('B'),

    /**
     * Cross Product Spread
     */
    CROSS_PRODUCT_SPREAD('C');

    private static final SpreadType[] BY_WIRE = new SpreadType[256];

    static {
        for (SpreadType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SpreadType(char wire) {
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
    public static SpreadType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
