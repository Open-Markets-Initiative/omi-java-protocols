package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums;

/**
 * timeInForce
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * DAY
     */
    DAY('0'),

    /**
     * GOOD_TILL_CANCEL
     */
    GOOD_TILL_CANCEL('1'),

    /**
     * IMMEDIATE_OR_CANCEL
     */
    IMMEDIATE_OR_CANCEL('3'),

    /**
     * FILL_OR_KILL
     */
    FILL_OR_KILL('4'),

    /**
     * GOOD_TILL_DATE
     */
    GOOD_TILL_DATE('6'),

    /**
     * AT_THE_CLOSE
     */
    AT_THE_CLOSE('7'),

    /**
     * GOOD_FOR_AUCTION
     */
    GOOD_FOR_AUCTION('A');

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
