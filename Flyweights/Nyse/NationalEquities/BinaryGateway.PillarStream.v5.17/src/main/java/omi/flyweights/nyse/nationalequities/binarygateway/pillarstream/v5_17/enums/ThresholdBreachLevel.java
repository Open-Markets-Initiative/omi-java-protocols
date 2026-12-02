package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Percentage level at which the threshold breach occurred.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ThresholdBreachLevel {

    /**
     * Not applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Greater than 50 percent
     */
    GREATER_THAN_50_PERCENT((short) 1),

    /**
     * Greater than 75 percent
     */
    GREATER_THAN_75_PERCENT((short) 2),

    /**
     * Greater than 90 percent
     */
    GREATER_THAN_90_PERCENT((short) 3),

    /**
     * Greater than 100 percent
     */
    GREATER_THAN_100_PERCENT((short) 4);

    private static final ThresholdBreachLevel[] BY_WIRE = new ThresholdBreachLevel[256];

    static {
        for (ThresholdBreachLevel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ThresholdBreachLevel(short wire) {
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
    public static ThresholdBreachLevel get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
