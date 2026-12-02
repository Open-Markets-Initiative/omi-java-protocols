package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_1.enums;

/**
 * posTransType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PosTransType {

    /**
     * EXERCISE
     */
    EXERCISE((short) 1),

    /**
     * AUTOMATIC_EXERCISE
     */
    AUTOMATIC_EXERCISE((short) 105),

    /**
     * EXERCISE_NOT_AUTOMATIC
     */
    EXERCISE_NOT_AUTOMATIC((short) 106);

    private static final PosTransType[] BY_WIRE = new PosTransType[256];

    static {
        for (PosTransType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PosTransType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PosTransType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
