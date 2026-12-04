package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.enums;

/**
 * Controls inclusion or exclusion of IOC and GTX orders in activity-based calculations and cancellations
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IocAttribution {

    /**
     * Not applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Include IOC and GTX orders in activity-based calculations and cancellations
     */
    INCLUDE_IOC((short) 1),

    /**
     * Exclude IOC and GTX orders from activity-based calculations and cancellations
     */
    EXCLUDE_IOC((short) 2);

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
