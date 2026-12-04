package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums;

/**
 * Indicates single-leg, multi-leg, or individual leg execution
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MultilegReportingType {

    /**
     * Single-leg security
     */
    SINGLE_LEG_SECURITY((short) 1),

    /**
     * Individual leg of a multi-leg security
     */
    INDIVIDUAL_LEG_OF_MULTI_LEG_SECURITY((short) 2),

    /**
     * Multi-leg security
     */
    MULTI_LEG_SECURITY((short) 3);

    private static final MultilegReportingType[] BY_WIRE = new MultilegReportingType[256];

    static {
        for (MultilegReportingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MultilegReportingType(short wire) {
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
    public static MultilegReportingType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
