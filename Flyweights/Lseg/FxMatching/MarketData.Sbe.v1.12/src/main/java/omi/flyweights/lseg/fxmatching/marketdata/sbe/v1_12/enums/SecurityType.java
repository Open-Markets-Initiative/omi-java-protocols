package omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.enums;

/**
 * Indicates type of security
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityType {

    /**
     * SPOT
     */
    FXSPOT((byte) 0),

    /**
     * NDF
     */
    FXNDF((byte) 1),

    /**
     * OPTION
     */
    FXFWD((byte) 2),

    /**
     * INVALID
     */
    FXSWAP((byte) 3),

    /**
     * INVALID
     */
    FXNDS((byte) 4),

    /**
     * INVALID
     */
    INVALID((byte) 127);

    private static final SecurityType[] BY_WIRE = new SecurityType[256];

    static {
        for (SecurityType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    SecurityType(byte wire) {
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
    public static SecurityType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
