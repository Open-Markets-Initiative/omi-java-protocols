package omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums;

/**
 * tdMode
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum TdMode {

    /**
     * CASH
     */
    CASH((byte) 1),

    /**
     * CROSS
     */
    CROSS((byte) 2),

    /**
     * ISOLATED
     */
    ISOLATED((byte) 3),

    /**
     * SPOT_ISOLATED
     */
    SPOT_ISOLATED((byte) 4);

    private static final TdMode[] BY_WIRE = new TdMode[256];

    static {
        for (TdMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    TdMode(byte wire) {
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
    public static TdMode get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
