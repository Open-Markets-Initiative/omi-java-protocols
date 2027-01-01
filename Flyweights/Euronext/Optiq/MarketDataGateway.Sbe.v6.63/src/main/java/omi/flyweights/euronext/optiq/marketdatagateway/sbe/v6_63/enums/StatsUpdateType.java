package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_63.enums;

/**
 * statsUpdateType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StatsUpdateType {

    /**
     * Daily_High
     */
    DAILY_HIGH((short) 5),

    /**
     * Daily_Low
     */
    DAILY_LOW((short) 6),

    /**
     * Yearly_High
     */
    YEARLY_HIGH((short) 7),

    /**
     * Yearly_Low
     */
    YEARLY_LOW((short) 8),

    /**
     * Lifetime_High
     */
    LIFETIME_HIGH((short) 9),

    /**
     * Lifetime_Low
     */
    LIFETIME_LOW((short) 10),

    /**
     * Variation_Last_Price
     */
    VARIATION_LAST_PRICE((short) 14),

    /**
     * Open_Price
     */
    OPEN_PRICE((short) 15),

    /**
     * Trade_Count
     */
    TRADE_COUNT((short) 16),

    /**
     * Last_Traded_Price
     */
    LAST_TRADED_PRICE((short) 17),

    /**
     * Percent_Variation_Previous_Close
     */
    PERCENT_VARIATION_PREVIOUS_CLOSE((short) 18),

    /**
     * Off_Book_Cumul_Qty
     */
    OFF_BOOK_CUMUL_QTY((short) 19),

    /**
     * On_Book_Auction_Cumul_Qty
     */
    ON_BOOK_AUCTION_CUMUL_QTY((short) 21),

    /**
     * On_Book_Continuous_Cumul_Qty
     */
    ON_BOOK_CONTINUOUS_CUMUL_QTY((short) 22),

    /**
     * On_and_Off_Book_Cumul_Qty
     */
    ON_AND_OFF_BOOK_CUMUL_QTY((short) 23),

    /**
     * Lifetime_Contract_High
     */
    LIFETIME_CONTRACT_HIGH((short) 24),

    /**
     * Lifetime_Contract_Low
     */
    LIFETIME_CONTRACT_LOW((short) 25);

    private static final StatsUpdateType[] BY_WIRE = new StatsUpdateType[256];

    static {
        for (StatsUpdateType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    StatsUpdateType(short wire) {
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
    public static StatsUpdateType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
