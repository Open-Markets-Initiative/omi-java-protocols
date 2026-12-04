package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums;

/**
 * Threshold level that was breached.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ThresholdBreachLevel {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Greater Than 100 Percent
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
