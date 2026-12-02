package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Time in force for the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Day
     */
    DAY('0'),

    /**
     * Good Til Cancel Gtc
     */
    GOOD_TIL_CANCEL_GTC('1'),

    /**
     * At The Open Opg
     */
    AT_THE_OPEN_OPG('2'),

    /**
     * Immediate Or Cancel Ioc
     */
    IMMEDIATE_OR_CANCEL_IOC('3'),

    /**
     * Fill Or Kill Fok
     */
    FILL_OR_KILL_FOK('4'),

    /**
     * Good Til Date Gtd Good Til Time Gtt
     */
    GOOD_TIL_DATE_GTD_GOOD_TIL_TIME_GTT('6'),

    /**
     * At The Close Atc
     */
    AT_THE_CLOSE_ATC('7'),

    /**
     * Regular Hours Only Rho
     */
    REGULAR_HOURS_ONLY_RHO('R');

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
