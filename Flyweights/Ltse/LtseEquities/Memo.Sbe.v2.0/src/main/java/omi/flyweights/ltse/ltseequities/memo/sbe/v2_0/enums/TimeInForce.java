package omi.flyweights.ltse.ltseequities.memo.sbe.v2_0.enums;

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
     * AtTheOpen
     */
    AT_THE_OPEN('2'),

    /**
     * ImmediateOrCancel
     */
    IMMEDIATE_OR_CANCEL('3'),

    /**
     * FillOrKill
     */
    FILL_OR_KILL('4'),

    /**
     * AtTheClose
     */
    AT_THE_CLOSE('7'),

    /**
     * GoodForTime
     */
    GOOD_FOR_TIME('A'),

    /**
     * RegularHoursOnly
     */
    REGULAR_HOURS_ONLY('F');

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
