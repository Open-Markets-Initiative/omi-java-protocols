package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

/**
 * Order Type (Table 8.3.3).
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SellOrderType {

    /**
     * Normal
     */
    NORMAL(0),

    /**
     * Take Or Kill
     */
    TAKE_OR_KILL(1),

    /**
     * Fill Or Kill
     */
    FILL_OR_KILL(2),

    /**
     * Iceberg
     */
    ICEBERG(4),

    /**
     * Stop Order
     */
    STOP_ORDER(8),

    /**
     * At Best
     */
    AT_BEST(16),

    /**
     * All Or Nothing
     */
    ALL_OR_NOTHING(32),

    /**
     * Rebid
     */
    REBID(64),

    /**
     * Close Order
     */
    CLOSE_ORDER(128),

    /**
     * Reverse Take Or Kill
     */
    REVERSE_TAKE_OR_KILL(256),

    /**
     * Market Order Fill Or Kill
     */
    MARKET_ORDER_FILL_OR_KILL(512),

    /**
     * Run Order
     */
    RUN_ORDER(1024),

    /**
     * Cover Order
     */
    COVER_ORDER(2048),

    /**
     * Market Order Take Or Kill
     */
    MARKET_ORDER_TAKE_OR_KILL(4096),

    /**
     * Suspend Order
     */
    SUSPEND_ORDER(16384),

    /**
     * Good Till Cancelled Order
     */
    GOOD_TILL_CANCELLED_ORDER(32768);

    private static final SellOrderType[] VALUES = values();

    private final int wire;

    SellOrderType(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SellOrderType get(int wire) {
        for (SellOrderType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
