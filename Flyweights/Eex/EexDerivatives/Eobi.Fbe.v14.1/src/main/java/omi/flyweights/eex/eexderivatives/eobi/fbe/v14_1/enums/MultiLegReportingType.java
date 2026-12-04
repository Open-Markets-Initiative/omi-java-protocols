package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * Defines the MultiLegReportingType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MultiLegReportingType {

    /**
     * Single Security
     */
    SINGLE_SECURITY((short) 1),

    /**
     * Individual Leg Of A Multi Leg Security
     */
    INDIVIDUAL_LEG_OF_A_MULTI_LEG_SECURITY((short) 2),

    /**
     * Multi Leg Security
     */
    MULTI_LEG_SECURITY((short) 3),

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
