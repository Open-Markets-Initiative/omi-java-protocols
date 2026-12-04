package omi.flyweights.memx.memxequities.memo.sbe.v1_1.enums;

/**
 * Defines the time during which an order is eligible for execution.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Day
     */
    DAY((short) 1),

    /**
     * ImmediateOrCancel
     */
    IMMEDIATE_OR_CANCEL((short) 2),

    /**
     * FillOrKill
     */
    FILL_OR_KILL((short) 3),

    /**
     * GoodForTime
     */
    GOOD_FOR_TIME((short) 4),

    /**
     * RegularHoursOnly
     */
    REGULAR_HOURS_ONLY((short) 5),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255);

    private static final TimeInForce[] BY_WIRE = new TimeInForce[256];

    static {
        for (TimeInForce value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TimeInForce(short wire) {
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
    public static TimeInForce get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
