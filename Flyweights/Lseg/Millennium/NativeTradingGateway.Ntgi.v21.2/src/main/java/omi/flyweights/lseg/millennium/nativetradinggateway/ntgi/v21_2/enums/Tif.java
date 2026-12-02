package omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.enums;

/**
 * Time qualifier of the order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Tif {

    /**
     * Day
     */
    DAY((short) 0),

    /**
     * Immediate Or Cancel Ioc
     */
    IMMEDIATE_OR_CANCEL_IOC((short) 3),

    /**
     * Fill Or Kill Fok
     */
    FILL_OR_KILL_FOK((short) 4),

    /**
     * At The Opening Opg
     */
    AT_THE_OPENING_OPG((short) 5),

    /**
     * Good Till Date Gtd
     */
    GOOD_TILL_DATE_GTD((short) 6),

    /**
     * Good Till Time Gtt
     */
    GOOD_TILL_TIME_GTT((short) 8),

    /**
     * At The Close Atc
     */
    AT_THE_CLOSE_ATC((short) 10),

    /**
     * Closing Price Cross Cpx
     */
    CLOSING_PRICE_CROSS_CPX((short) 12),

    /**
     * Good For Auction Gfa
     */
    GOOD_FOR_AUCTION_GFA((short) 50),

    /**
     * Good For Intraday Auction Gfx
     */
    GOOD_FOR_INTRADAY_AUCTION_GFX((short) 51),

    /**
     * Good For Scheduled Auction Gfs
     */
    GOOD_FOR_SCHEDULED_AUCTION_GFS((short) 52),

    /**
     * Auction Volume Discovery Avd
     */
    AUCTION_VOLUME_DISCOVERY_AVD((short) 54),

    /**
     * Auction Volume Close Avc
     */
    AUCTION_VOLUME_CLOSE_AVC((short) 55);

    private static final Tif[] BY_WIRE = new Tif[256];

    static {
        for (Tif value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Tif(short wire) {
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
    public static Tif get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
