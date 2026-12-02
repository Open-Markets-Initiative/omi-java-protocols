package omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_55.enums;

/**
 * Defines the TimeInForce values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Day Default
     */
    DAY_DEFAULT('0'),

    /**
     * Gtc Allowed But Treated As Day
     */
    GTC_ALLOWED_BUT_TREATED_AS_DAY('1'),

    /**
     * At The Open Bzx Only
     */
    AT_THE_OPEN_BZX_ONLY('2'),

    /**
     * Ioc
     */
    IOC('3'),

    /**
     * Fok
     */
    FOK('4'),

    /**
     * Gtx Early Trading Session Until End Of Post Market Session
     */
    GTX_EARLY_TRADING_SESSION_UNTIL_END_OF_POST_MARKET_SESSION('5'),

    /**
     * Gtd
     */
    GTD('6'),

    /**
     * At The Close Bzx Only
     */
    AT_THE_CLOSE_BZX_ONLY('7'),

    /**
     * Pre Pre Market Trading Session Until End Of Regular Session
     */
    PRE_PRE_MARKET_TRADING_SESSION_UNTIL_END_OF_REGULAR_SESSION('E'),

    /**
     * Rho Regular Hours Session Only
     */
    RHO_REGULAR_HOURS_SESSION_ONLY('R'),

    /**
     * Ptd Pre Market Trading Session Expires At Earlier Of Expire Time Or End Of Post Market Session
     */
    PTD_PRE_MARKET_TRADING_SESSION_EXPIRES_AT_EARLIER_OF_EXPIRE_TIME_OR_END_OF_POST_MARKET_SESSION('T'),

    /**
     * Ptx Pre Market Trading Session Until End Of Post Market Session
     */
    PTX_PRE_MARKET_TRADING_SESSION_UNTIL_END_OF_POST_MARKET_SESSION('X');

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
