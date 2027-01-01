package omi.flyweights.eurex.t7.xti.fbe.v15_0.enums;

/**
 * Defines the MidPointType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MidPointType {

    /**
     * Midpoint order
     */
    MID_POINT((short) 1),

    /**
     * Midpoint sweep order
     */
    MID_POINT_SWEEP((short) 2),

    /**
     * Midpoint order - Book Only
     */
    MID_POINT_MBO((short) 3),

    /**
     * Midpoint order - Counterparty Resting Time Restriction
     */
    MID_POINT_CRT((short) 4),

    /**
     * Midpoint order - Book Only and Counterparty Resting Time Restriction
     */
    MID_POINT_CRT_MBO((short) 5),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final MidPointType[] BY_WIRE = new MidPointType[256];

    static {
        for (MidPointType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MidPointType(short wire) {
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
    public static MidPointType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
