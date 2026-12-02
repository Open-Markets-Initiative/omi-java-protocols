package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Session phase
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionSubId {

    /**
     * Pre Trading Not Started
     */
    PRE_TRADING_NOT_STARTED((short) 1),

    /**
     * Scheduled Opening Auction
     */
    SCHEDULED_OPENING_AUCTION((short) 2),

    /**
     * Continuous Trading
     */
    CONTINUOUS_TRADING((short) 3),

    /**
     * Scheduled Closing Auction
     */
    SCHEDULED_CLOSING_AUCTION((short) 4),

    /**
     * Post Trading
     */
    POST_TRADING((short) 5),

    /**
     * Scheduled Intraday Auction
     */
    SCHEDULED_INTRADAY_AUCTION((short) 6),

    /**
     * Unscheduled Intraday Auction
     */
    UNSCHEDULED_INTRADAY_AUCTION((short) 9),

    /**
     * Trading Period At Closing Price Tal
     */
    TRADING_PERIOD_AT_CLOSING_PRICE_TAL((short) 100),

    /**
     * End of closing auction and beginning of TAL period for instruments without extension
     */
    END_OF_CLOSING_AUCTION_BEGINNING_OF_TAL((short) 101),

    /**
     * Publication Of Previous Day Special Operations
     */
    PUBLICATION_OF_PREVIOUS_DAY_SPECIAL_OPERATIONS((short) 201),

    /**
     * Not Started
     */
    NOT_STARTED((short) 202),

    /**
     * Open
     */
    OPEN((short) 203),

    /**
     * Closed
     */
    CLOSED((short) 204);

    private static final TradingSessionSubId[] BY_WIRE = new TradingSessionSubId[256];

    static {
        for (TradingSessionSubId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingSessionSubId(short wire) {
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
    public static TradingSessionSubId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
