package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_56.enums;

/**
 * timeInForce
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForceOptional {

    /**
     * Day
     */
    DAY((short) 0),

    /**
     * Good_Till_Cancel
     */
    GOOD_TILL_CANCEL((short) 1),

    /**
     * Valid_for_Uncrossing
     */
    VALID_FOR_UNCROSSING((short) 2),

    /**
     * Immediate_or_Cancel
     */
    IMMEDIATE_OR_CANCEL((short) 3),

    /**
     * Fill_or_Kill
     */
    FILL_OR_KILL((short) 4),

    /**
     * Good_till_Time
     */
    GOOD_TILL_TIME((short) 5),

    /**
     * Good_till_Date
     */
    GOOD_TILL_DATE((short) 6),

    /**
     * Valid_for_Closing_Uncrossing
     */
    VALID_FOR_CLOSING_UNCROSSING((short) 7),

    /**
     * Valid_for_Session
     */
    VALID_FOR_SESSION((short) 8),

    /**
     * Good_Till_Month__GTM_
     */
    GOOD_TILL_MONTH_GTM((short) 10),

    /**
     * timeInForce
     */
    NO_VALUE((short) 255);

    private static final TimeInForceOptional[] BY_WIRE = new TimeInForceOptional[256];

    static {
        for (TimeInForceOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TimeInForceOptional(short wire) {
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
    public static TimeInForceOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
