package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the Duration values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Duration {

    /**
     * NEAR
     */
    NEAR((short) 1),

    /**
     * MID
     */
    MID((short) 2),

    /**
     * FAR
     */
    FAR((short) 3),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final Duration[] BY_WIRE = new Duration[256];

    static {
        for (Duration value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Duration(short wire) {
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
    public static Duration get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
