package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums;

/**
 * ordType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrdTypeCrossOrdTypeOptional {

    /**
     * MARKET
     */
    MARKET('1'),

    /**
     * LIMIT
     */
    LIMIT('2'),

    /**
     * ordType
     */
    NO_VALUE('0');

    private static final OrdTypeCrossOrdTypeOptional[] BY_WIRE = new OrdTypeCrossOrdTypeOptional[256];

    static {
        for (OrdTypeCrossOrdTypeOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrdTypeCrossOrdTypeOptional(char wire) {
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
    public static OrdTypeCrossOrdTypeOptional get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
