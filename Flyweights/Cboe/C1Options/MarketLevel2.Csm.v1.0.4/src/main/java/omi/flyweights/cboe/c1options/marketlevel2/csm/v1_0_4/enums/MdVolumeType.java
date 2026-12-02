package omi.flyweights.cboe.c1options.marketlevel2.csm.v1_0_4.enums;

/**
 * Defines the MdVolumeType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdVolumeType {

    /**
     * Total Limit
     */
    TOTAL_LIMIT((short) 0),

    /**
     * Customer Limit
     */
    CUSTOMER_LIMIT((short) 1),

    /**
     * Total Contingency (All or None)
     */
    TOTAL_CONTINGENCY_ALL_OR_NONE((short) 2),

    /**
     * Customer Contingency (All or None)
     */
    CUSTOMER_CONTINGENCY_ALL_OR_NONE((short) 3);

    private static final MdVolumeType[] BY_WIRE = new MdVolumeType[256];

    static {
        for (MdVolumeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MdVolumeType(short wire) {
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
    public static MdVolumeType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
