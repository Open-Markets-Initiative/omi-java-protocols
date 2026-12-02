package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_2.enums;

/**
 * timeInForce
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForceSimple {

    /**
     * DAY
     */
    DAY('0'),

    /**
     * IMMEDIATE_OR_CANCEL
     */
    IMMEDIATE_OR_CANCEL('3'),

    /**
     * FILL_OR_KILL
     */
    FILL_OR_KILL('4');

    private static final TimeInForceSimple[] BY_WIRE = new TimeInForceSimple[256];

    static {
        for (TimeInForceSimple value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TimeInForceSimple(char wire) {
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
    public static TimeInForceSimple get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
