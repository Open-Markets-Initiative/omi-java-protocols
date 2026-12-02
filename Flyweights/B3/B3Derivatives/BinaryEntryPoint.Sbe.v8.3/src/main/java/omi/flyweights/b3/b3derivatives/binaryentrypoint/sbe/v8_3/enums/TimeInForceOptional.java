package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.enums;

/**
 * timeInForce
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForceOptional {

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
    GOOD_FOR_AUCTION('A'),

    /**
     * timeInForce
     */
    NO_VALUE('0');

    private static final TimeInForceOptional[] BY_WIRE = new TimeInForceOptional[256];

    static {
        for (TimeInForceOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TimeInForceOptional(char wire) {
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
    public static TimeInForceOptional get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
