package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums;

/**
 * TimeInForce
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Day
     */
    DAY('0'),

    /**
     * Gtc
     */
    GTC('1'),

    /**
     * At The Open
     */
    AT_THE_OPEN('2'),

    /**
     * Ioc
     */
    IOC('3'),

    /**
     * Fok
     */
    FOK('4'),

    /**
     * Gtd
     */
    GTD('6'),

    /**
     * At The Closee
     */
    AT_THE_CLOSEE('7');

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
