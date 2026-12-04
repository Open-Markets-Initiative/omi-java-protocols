package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * Identifies the category of the transmitted message, and selects the Message Text that follows the header
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageCategory {

    /**
     * System specific information the Ids provides to Data Vendors, of one of four types
     */
    CONTROL_MESSAGE('K'),

    /**
     * Transmitted when an instrument trade occurs in the trading platform or the clearing system
     */
    TRADE_MESSAGE('A'),

    /**
     * Transmitted when at least one side of the supported Quote levels for the given instrument becomes changed. The Ids will not send a Quote level that contains no data
     */
    QUOTE_MESSAGE('B'),

    /**
     * Transmitted every time the trading platform calculates the price of a given index
     */
    INDEX_MESSAGE('C'),

    /**
     * Transmitted for each instrument right after the corresponding market status changes to End of Day
     */
    INSTRUMENT_SUMMARY_MESSAGE('G'),

    /**
     * Transmitted when an instrument trade cancellation occurs in the trading platform or clearing system
     */
    CANCELLED_TRADE_MESSAGE('I'),

    /**
     * Transmitted for every instrument whose closing price has been calculated by the trading platform, and again whenever the trading platform recalculates one
     */
    CLOSING_PRICE_MESSAGE('L'),

    /**
     * Transmitted whenever the trading platform calculates a Projected Auction, Auction Open or Projected Close price for the instrument
     */
    PROJECTED_AUCTION_AUCTION_OPEN_PROJECTED_CLOSE_PRICE_MESSAGE('M'),

    /**
     * Transmitted at the beginning of the trading day, and whenever the static High and Low limits for the given instrument change
     */
    HIGH_LOW_LIMIT_MODIFICATION_MESSAGE('N'),

    /**
     * Transmitted at the beginning of the trading day, and whenever the instrument changes its trading phase or its status
     */
    INSTRUMENT_STATE_MESSAGE('O'),

    /**
     * Transmitted whenever the market changes its status
     */
    MARKET_STATUS_MESSAGE('P'),

    /**
     * Transmitted at the beginning of the trading session for an order whose lifetime spans multiple days, when a new order is entered in the trading platform, and when an already placed order is changed. It is not transmitted for Combinations
     */
    ORDER_MESSAGE('Q'),

    /**
     * Transmitted whenever an order is cancelled. It is not transmitted for Combinations
     */
    CANCELLED_ORDER_MESSAGE('R'),

    /**
     * Transmitted with no predefined triggering event
     */
    EXCHANGE_NOTIFICATIONS_MESSAGE('S');

    private static final MessageCategory[] BY_WIRE = new MessageCategory[256];

    static {
        for (MessageCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageCategory(char wire) {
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
    public static MessageCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
