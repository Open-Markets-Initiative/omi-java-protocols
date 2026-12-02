package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.enums;

/**
 * ordType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SimpleOrdtype {

    /**
     * MARKET
     */
    MARKET('1'),

    /**
     * LIMIT
     */
    LIMIT('2');

    private static final SimpleOrdtype[] BY_WIRE = new SimpleOrdtype[256];

    static {
        for (SimpleOrdtype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SimpleOrdtype(char wire) {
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
    public static SimpleOrdtype get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
