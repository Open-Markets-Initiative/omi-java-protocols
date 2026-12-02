package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.enums;

/**
 * MMT Level 3.3
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossingTrade {

    /**
     * Crossing Trade
     */
    CROSSING_TRADE('X'),

    /**
     * Not Specified
     */
    NOT_SPECIFIED('-');

    private static final CrossingTrade[] BY_WIRE = new CrossingTrade[256];

    static {
        for (CrossingTrade value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CrossingTrade(char wire) {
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
    public static CrossingTrade get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
