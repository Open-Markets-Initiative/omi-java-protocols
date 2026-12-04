package omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums;

/**
 * execType
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ExecType {

    /**
     * MAKER
     */
    MAKER((byte) 0),

    /**
     * TAKER
     */
    TAKER((byte) 1);

    private static final ExecType[] BY_WIRE = new ExecType[256];

    static {
        for (ExecType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ExecType(byte wire) {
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
    public static ExecType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
