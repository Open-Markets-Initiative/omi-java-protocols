package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums;

/**
 * Time in Force
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Regular Hours Only
     */
    REGULAR_HOURS_ONLY('R'),

    /**
     * Immediate Or Cancel
     */
    IMMEDIATE_OR_CANCEL('I'),

    /**
     * Day
     */
    DAY('D'),

    /**
     * Fill Or Kill
     */
    FILL_OR_KILL('F'),

    /**
     * Good Until Time
     */
    GOOD_UNTIL_TIME('T'),

    /**
     * GTX
     */
    GOOD_UNTIL_EXTENDED_DAY('E');

    private static final TimeInForce[] BY_WIRE = new TimeInForce[256];

    static {
        for (TimeInForce value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TimeInForce(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TimeInForce get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
