package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * GTD orders are not supported
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * 0 = Day
     */
    DAY('0'),

    /**
     * 3 = Immediate or Cancel (IOC)
     */
    IMMEDIATE_OR_CANCEL_IOC('3'),

    /**
     * 4 = Fill or Kill (FOK)
     */
    FILL_OR_KILL_FOK('4'),

    /**
     * 7 = At-the-close (ATC)
     */
    AT_THE_CLOSE_ATC('7');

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
