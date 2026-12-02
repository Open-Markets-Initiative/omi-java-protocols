package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * IOC Attribution enum
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IocAttribution {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Include IOC orders in activity-based calculations
     */
    INCLUDE_IOC_ORDERS((short) 1),

    /**
     * Exclude IOC orders from activity-based calculations
     */
    EXCLUDE_IOC_ORDERS((short) 2);

    private static final IocAttribution[] BY_WIRE = new IocAttribution[256];

    static {
        for (IocAttribution value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IocAttribution(short wire) {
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
    public static IocAttribution get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
