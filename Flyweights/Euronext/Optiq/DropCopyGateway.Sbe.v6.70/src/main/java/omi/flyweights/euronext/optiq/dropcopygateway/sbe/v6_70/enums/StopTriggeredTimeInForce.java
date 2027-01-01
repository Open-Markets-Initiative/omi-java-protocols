package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.enums;

/**
 * stopTriggeredTimeInForce
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StopTriggeredTimeInForce {

    /**
     * Day
     */
    DAY((short) 0),

    /**
     * Good_Till_Cancel
     */
    GOOD_TILL_CANCEL((short) 1),

    /**
     * Immediate_or_Cancel
     */
    IMMEDIATE_OR_CANCEL((short) 3),

    /**
     * Good_till_Date
     */
    GOOD_TILL_DATE((short) 6),

    /**
     * Good_Till_Month__GTM_
     */
    GOOD_TILL_MONTH_GTM((short) 10),

    /**
     * stopTriggeredTimeInForce
     */
    NO_VALUE((short) 255);

    private static final StopTriggeredTimeInForce[] BY_WIRE = new StopTriggeredTimeInForce[256];

    static {
        for (StopTriggeredTimeInForce value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    StopTriggeredTimeInForce(short wire) {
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
    public static StopTriggeredTimeInForce get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
