package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums;

/**
 * ordType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Ordtype {

    /**
     * MARKET
     */
    MARKET('1'),

    /**
     * LIMIT
     */
    LIMIT('2'),

    /**
     * STOP_LOSS
     */
    STOP_LOSS('3'),

    /**
     * STOP_LIMIT
     */
    STOP_LIMIT('4'),

    /**
     * MARKET_WITH_LEFTOVER_AS_LIMIT
     */
    MARKET_WITH_LEFTOVER_AS_LIMIT('K'),

    /**
     * RLP
     */
    RLP('W'),

    /**
     * PEGGED_MIDPOINT
     */
    PEGGED_MIDPOINT('P');

    private static final Ordtype[] BY_WIRE = new Ordtype[256];

    static {
        for (Ordtype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Ordtype(char wire) {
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
    public static Ordtype get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
