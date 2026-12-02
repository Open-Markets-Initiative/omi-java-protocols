package omi.flyweights.nasdaq.mrxoptions.spreaddepthofmarket.glimpse.v2_02.enums;

/**
 * Indicates the side of the leg
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Side {

    /**
     * Leg is on Buy side
     */
    LEG_IS_ON_BUY_SIDE('B'),

    /**
     * Leg is on Sell side
     */
    LEG_IS_ON_SELL_SIDE('S');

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
