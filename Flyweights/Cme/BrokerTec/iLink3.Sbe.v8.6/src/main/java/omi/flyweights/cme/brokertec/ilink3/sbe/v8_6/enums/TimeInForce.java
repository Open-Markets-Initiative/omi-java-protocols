package omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.enums;

/**
 * Specifies how long the order remains in effect
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Day
     */
    DAY((short) 0),

    /**
     * Good Till Cancel
     */
    GOOD_TILL_CANCEL((short) 1),

    /**
     * Fill And Kill
     */
    FILL_AND_KILL((short) 3),

    /**
     * Fill Or Kill
     */
    FILL_OR_KILL((short) 4),

    /**
     * Good Till Date
     */
    GOOD_TILL_DATE((short) 6),

    /**
     * Good For Session
     */
    GOOD_FOR_SESSION((short) 99),

    /**
     * Null
     */
    NULL((short) 255),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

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
