package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_1.enums;

/**
 * crossPrioritization
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CrossPrioritization {

    /**
     * NONE
     */
    NONE((short) 0),

    /**
     * BUY_SIDE_IS_PRIORITIZED
     */
    BUY_SIDE_IS_PRIORITIZED((short) 1),

    /**
     * SELL_SIDE_IS_PRIORITIZED
     */
    SELL_SIDE_IS_PRIORITIZED((short) 2),

    /**
     * crossPrioritization
     */
    NO_VALUE((short) 255);

    private static final CrossPrioritization[] BY_WIRE = new CrossPrioritization[256];

    static {
        for (CrossPrioritization value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CrossPrioritization(short wire) {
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
    public static CrossPrioritization get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
