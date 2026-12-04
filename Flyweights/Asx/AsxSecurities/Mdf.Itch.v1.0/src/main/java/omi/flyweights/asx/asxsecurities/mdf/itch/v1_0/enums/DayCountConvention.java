package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Day Count Convention
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DayCountConvention {

    /**
     * Blank
     */
    BLANK((short) 0),

    /**
     * ACTACT
     */
    ACTACT((short) 1),

    /**
     * ACTAFB
     */
    ACTAFB((short) 2),

    /**
     * EU30360
     */
    EU_30360((short) 3),

    /**
     * US30360
     */
    US_30360((short) 4),

    /**
     * ACT365
     */
    ACT_365((short) 5),

    /**
     * ACT360
     */
    ACT_360((short) 6);

    private static final DayCountConvention[] BY_WIRE = new DayCountConvention[256];

    static {
        for (DayCountConvention value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DayCountConvention(short wire) {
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
    public static DayCountConvention get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
