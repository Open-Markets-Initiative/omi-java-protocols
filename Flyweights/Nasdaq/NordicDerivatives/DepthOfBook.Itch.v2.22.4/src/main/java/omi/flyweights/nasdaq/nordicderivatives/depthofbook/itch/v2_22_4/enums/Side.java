package omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.enums;

/**
 * The type of order. Values: B = buy order, S = sell order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Side {

    /**
     * Buy order; in the Quote Request Message, buy quote requested
     */
    BUY('B'),

    /**
     * Sell order; in the Quote Request Message, sell quote requested
     */
    SELL('S'),

    /**
     * Request for cross, stated for the Quote Request Message only
     */
    REQUEST_FOR_CROSS('C'),

    /**
     * Space: set in the Trade Message for anonymous markets; in the Quote Request Message, double-sided quote requested
     */
    BLANK(' ');

    private static final Side[] BY_WIRE = new Side[256];

    static {
        for (Side value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Side(char wire) {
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
    public static Side get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
