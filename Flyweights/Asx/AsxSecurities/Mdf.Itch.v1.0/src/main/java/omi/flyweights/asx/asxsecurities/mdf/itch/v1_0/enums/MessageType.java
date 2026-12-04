package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Sent every second for which at least one MDF message is being generated.
     */
    SECONDS_MESSAGE('T'),

    /**
     * Disseminated at the start of each trading day for all active securities, including halted securities.
     */
    ORDER_BOOK_DIRECTORY_MESSAGE('R'),

    /**
     * Disseminated at the start of each trading day for all active Exchanges in the system.
     */
    EXCHANGE_DIRECTORY_MESSAGE('e'),

    /**
     * Disseminated at the start of each trading day for all active Markets in the system.
     */
    MARKET_DIRECTORY_MESSAGE('m'),

    /**
     * Provides a mapping between a combination order book and one of the combination leg order books.
     */
    COMBINATION_ORDER_BOOK_LEG_DIRECTORY_MESSAGE('M'),

    /**
     * Contains information on a tick size for a price range.
     */
    TICK_SIZE_TABLE_ENTRY_MESSAGE('L'),

    /**
     * Displays the entries of assigned Corporate Action Codes to Order Books.
     */
    CORPORATE_ACTION_ENTRY_MESSAGE('C'),

    /**
     * Provides additional information that are valid only for Fixed Income instruments; sent for all instruments.
     */
    ORDER_BOOK_DIRECTORY_EXTENSION_MESSAGE('f'),

    /**
     * Used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Relays information on state changes.
     */
    ORDER_BOOK_STATE_MESSAGE('O'),

    /**
     * Relays information on the current business date.
     */
    BUSINESS_DATE_MESSAGE('B'),

    /**
     * Received when a recovery is done and it has reached the end.
     */
    END_OF_RECOVERY_MESSAGE('g'),

    /**
     * Received when the State of an Instrument is changed at any of the applicable levels.
     */
    INSTRUMENT_STATUS_MESSAGE('t'),

    /**
     * Used when auctions occur; provides the changes in equilibrium price.
     */
    EQUILIBRIUM_PRICE_MESSAGE('Z'),

    /**
     * Publishes order book Prices per Price level.
     */
    MARKET_BY_PRICE_MESSAGE('b'),

    /**
     * Publishes Trade Statistics per Orderbook ID for the current Trading Day.
     */
    TRADE_STATISTICS_MESSAGE('I'),

    /**
     * Publishes Reference Prices per Price Types.
     */
    REFERENCE_PRICE_MESSAGE('Q'),

    /**
     * Used for sending index price information.
     */
    INDEX_MESSAGE('J'),

    /**
     * Publishes Open Interest.
     */
    OPEN_INTEREST_MESSAGE('h'),

    /**
     * Publishes Trade Ticker.
     */
    TRADE_TICKER_MESSAGE('i'),

    /**
     * Provides an update to the price limits or circuit breaker limits for an order book.
     */
    PRICE_LIMITS_MESSAGE('k'),

    /**
     * Publishes Market Announcements for Order Books, Markets, Underlyings or Exchanges.
     */
    MARKET_ANNOUNCEMENT_MESSAGE('N'),

    /**
     * Returns the current MDF sequence number to be used when connecting to the MDF feed (Glimpse).
     */
    END_OF_SNAPSHOT_MESSAGE('G');

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageType(char wire) {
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
    public static MessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
