package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_56.enums;

/**
 * expiryCycleType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExpiryCycleType {

    /**
     * Daily
     */
    DAILY((short) 1),

    /**
     * Weekly
     */
    WEEKLY((short) 2),

    /**
     * Monthly
     */
    MONTHLY((short) 3),

    /**
     * Quarterly
     */
    QUARTERLY((short) 4),

    /**
     * Half_Yearly
     */
    HALF_YEARLY((short) 5),

    /**
     * Yearly
     */
    YEARLY((short) 6),

    /**
     * expiryCycleType
     */
    NO_VALUE((short) 255);

    private static final ExpiryCycleType[] BY_WIRE = new ExpiryCycleType[256];

    static {
        for (ExpiryCycleType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExpiryCycleType(short wire) {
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
    public static ExpiryCycleType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
