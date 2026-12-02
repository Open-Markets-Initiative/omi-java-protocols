package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * ordType
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum OrdTypeOptional {

    /**
     * Market
     */
    MARKET((byte) 1),

    /**
     * Limit
     */
    LIMIT((byte) 2),

    /**
     * ordType
     */
    NO_VALUE((byte) -128);

    private static final OrdTypeOptional[] BY_WIRE = new OrdTypeOptional[256];

    static {
        for (OrdTypeOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    OrdTypeOptional(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static OrdTypeOptional get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
