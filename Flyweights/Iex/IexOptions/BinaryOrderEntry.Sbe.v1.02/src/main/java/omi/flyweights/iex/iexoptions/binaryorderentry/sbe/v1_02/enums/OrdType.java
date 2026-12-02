package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * ordType
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum OrdType {

    /**
     * Market
     */
    MARKET((byte) 1),

    /**
     * Limit
     */
    LIMIT((byte) 2);

    private static final OrdType[] BY_WIRE = new OrdType[256];

    static {
        for (OrdType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    OrdType(byte wire) {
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
    public static OrdType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
