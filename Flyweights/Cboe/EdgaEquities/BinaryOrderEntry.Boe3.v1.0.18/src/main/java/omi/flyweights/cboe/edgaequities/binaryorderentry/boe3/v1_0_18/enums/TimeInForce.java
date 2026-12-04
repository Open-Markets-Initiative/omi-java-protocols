package omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.enums;

/**
 * Time in force
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Early Trading Session until end of Regular Session (EDGX only effective 12/07/26: Overnight Trading Session until end of Regular Session)
     */
    DAY_DEFAULT('0'),

    /**
     * Gtc Allowed But Treated As Day
     */
    GTC_ALLOWED_BUT_TREATED_AS_DAY('1'),

    /**
     * At The Open Bzx Only And Cboe Listed Securities Only
     */
    AT_THE_OPEN_BZX_ONLY_AND_CBOE_LISTED_SECURITIES_ONLY('2'),

    /**
     * Ioc Portion Not Filled Immediately Is Cancelled
     */
    IOC_PORTION_NOT_FILLED_IMMEDIATELY_IS_CANCELLED('3'),

    /**
     * An IOC where the entire size must be filled, else the order will be cancelled back
     */
    FOK('4'),

    /**
     * Early Trading Session until end of Post-Market Session (EDGX only effective 12/07/26: Overnight Trading Session until end of Post-Market Session)
     */
    GTX('5'),

    /**
     * Early Trading Session; expires at earlier of ExpireTime or end of Post-Market Session (EDGX only effective 12/07/26: Overnight Trading Session; expires at earlier of specified ExpireTime or end of Post-Market Session)
     */
    GTD('6'),

    /**
     * BZX only and applicable to Cboe Listed securities and Cboe Market Close symbols
     */
    AT_THE_CLOSE('7'),

    /**
     * Pre Pre Market Trading Session Until End Of Regular Session
     */
    PRE_PRE_MARKET_TRADING_SESSION_UNTIL_END_OF_REGULAR_SESSION('E'),

    /**
     * Rtp Regular Hours And Post Market Session
     */
    RTP_REGULAR_HOURS_AND_POST_MARKET_SESSION('P'),

    /**
     * Rho Regular Hours Session Only
     */
    RHO_REGULAR_HOURS_SESSION_ONLY('R'),

    /**
     * Pre-Market Trading Session; expires at earlier of specified ExpireTime or end of Post-Market Session
     */
    PTD('T'),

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
