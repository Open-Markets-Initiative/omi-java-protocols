package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Collar expression (percentage or absolute value in reference price)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CollarExpression {

    /**
     * Percentage
     */
    PERCENTAGE((short) 1),

    /**
     * Absolute value
     */
    ABSOLUTE_VALUE((short) 2);

    private static final CollarExpression[] BY_WIRE = new CollarExpression[256];

    static {
        for (CollarExpression value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CollarExpression(short wire) {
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
    public static CollarExpression get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
