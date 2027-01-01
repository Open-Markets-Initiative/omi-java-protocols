package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the MultiLegReportingType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MultiLegReportingType {

    /**
     * Single Order
     */
    SINGLE_SECURITY((short) 1),

    /**
     * Individual Leg of a Complex Order
     */
    INDIVIDUAL_LEG_OF_A_MULTILEG_SECURITY((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final MultiLegReportingType[] BY_WIRE = new MultiLegReportingType[256];

    static {
        for (MultiLegReportingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MultiLegReportingType(short wire) {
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
    public static MultiLegReportingType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
