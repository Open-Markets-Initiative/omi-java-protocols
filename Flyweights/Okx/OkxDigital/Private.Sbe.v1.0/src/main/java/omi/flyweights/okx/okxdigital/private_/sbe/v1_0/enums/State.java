package omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums;

/**
 * state
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum State {

    /**
     * CANCELED
     */
    CANCELED((byte) 2),

    /**
     * LIVE
     */
    LIVE((byte) 3),

    /**
     * PARTIALLY_FILLED
     */
    PARTIALLY_FILLED((byte) 4),

    /**
     * FILLED
     */
    FILLED((byte) 5),

    /**
     * MMP_CANCELED
     */
    MMP_CANCELED((byte) 6);

    private static final State[] BY_WIRE = new State[256];

    static {
        for (State value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    State(byte wire) {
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
    public static State get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
