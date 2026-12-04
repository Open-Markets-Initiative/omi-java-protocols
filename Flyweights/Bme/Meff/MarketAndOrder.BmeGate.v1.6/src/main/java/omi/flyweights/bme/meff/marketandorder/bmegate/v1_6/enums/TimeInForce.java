package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums;

/**
 * GTD orders are not supported
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Day (0)
     */
    DAY('0'),

    /**
     * At Opening (2)
     */
    AT_OPENING('2'),

    /**
     * IOC (3)
     */
    IMMEDIATE_OR_CANCEL('3'),

    /**
     * FOK (4)
     */
    FILL_OR_KILL('4');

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
