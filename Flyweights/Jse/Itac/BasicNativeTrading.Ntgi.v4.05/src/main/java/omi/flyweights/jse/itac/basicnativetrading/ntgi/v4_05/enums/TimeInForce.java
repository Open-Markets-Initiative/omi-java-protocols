package omi.flyweights.jse.itac.basicnativetrading.ntgi.v4_05.enums;

/**
 * How long the order remains in effect
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Day
     */
    DAY((short) 0),

    /**
     * Good Till Cancel Gtc
     */
    GOOD_TILL_CANCEL_GTC((short) 1),

    /**
     * Immediate Or Cancel Ioc
     */
    IMMEDIATE_OR_CANCEL_IOC((short) 3),

    /**
     * Fill Or Kill Fok
     */
    FILL_OR_KILL_FOK((short) 4),

    /**
     * At The Open Opg
     */
    AT_THE_OPEN_OPG((short) 5),

    /**
     * Good Till Date Gtd
     */
    GOOD_TILL_DATE_GTD((short) 6),

    /**
     * Good Till Time Gtt
     */
    GOOD_TILL_TIME_GTT((short) 8),

    /**
     * Good For Auction Gfa
     */
    GOOD_FOR_AUCTION_GFA((short) 9),

    /**
     * At The Close Atc
     */
    AT_THE_CLOSE_ATC((short) 10),

    /**
     * Closing Price Cross Cpx
     */
    CLOSING_PRICE_CROSS_CPX((short) 12),

    /**
     * Good For Eod Volume Auction Uncross Gdx
     */
    GOOD_FOR_EOD_VOLUME_AUCTION_UNCROSS_GDX((short) 50),

    /**
     * Good For Intraday Auction Gfx
     */
    GOOD_FOR_INTRADAY_AUCTION_GFX((short) 51);

    private static final TimeInForce[] BY_WIRE = new TimeInForce[256];

    static {
        for (TimeInForce value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TimeInForce(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TimeInForce get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
