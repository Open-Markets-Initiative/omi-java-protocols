package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Sent every second for which at least one MDF message is being generated.
     */
    SECONDS_MESSAGE('T', "Sent every second for which at least one MDF message is being generated."),

    /**
     * Disseminated at the start of each trading day for all active securities, including halted securities.
     */
    ORDER_BOOK_DIRECTORY_MESSAGE('R', "Disseminated at the start of each trading day for all active securities, including halted securities."),

    /**
     * Disseminated at the start of each trading day for all active Exchanges in the system.
     */
    EXCHANGE_DIRECTORY_MESSAGE('e', "Disseminated at the start of each trading day for all active Exchanges in the system."),

    /**
     * Disseminated at the start of each trading day for all active Markets in the system.
     */
    MARKET_DIRECTORY_MESSAGE('m', "Disseminated at the start of each trading day for all active Markets in the system."),

    /**
     * Provides a mapping between a combination order book and one of the combination leg order books.
     */
    COMBINATION_ORDER_BOOK_LEG_DIRECTORY_MESSAGE('M', "Provides a mapping between a combination order book and one of the combination leg order books."),

    /**
     * Contains information on a tick size for a price range.
     */
    TICK_SIZE_TABLE_ENTRY_MESSAGE('L', "Contains information on a tick size for a price range."),

    /**
     * Displays the entries of assigned Corporate Action Codes to Order Books.
     */
    CORPORATE_ACTION_ENTRY_MESSAGE('C', "Displays the entries of assigned Corporate Action Codes to Order Books."),

    /**
     * Provides additional information that are valid only for Fixed Income instruments; sent for all instruments.
     */
    ORDER_BOOK_DIRECTORY_EXTENSION_MESSAGE('f', "Provides additional information that are valid only for Fixed Income instruments; sent for all instruments."),

    /**
     * Used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S', "Used to signal a market or data feed handler event."),

    /**
     * Relays information on state changes.
     */
    ORDER_BOOK_STATE_MESSAGE('O', "Relays information on state changes."),

    /**
     * Relays information on the current business date.
     */
    BUSINESS_DATE_MESSAGE('B', "Relays information on the current business date."),

    /**
     * Received when a recovery is done and it has reached the end.
     */
    END_OF_RECOVERY_MESSAGE('g', "Received when a recovery is done and it has reached the end."),

    /**
     * Received when the State of an Instrument is changed at any of the applicable levels.
     */
    INSTRUMENT_STATUS_MESSAGE('t', "Received when the State of an Instrument is changed at any of the applicable levels."),

    /**
     * Used when auctions occur; provides the changes in equilibrium price.
     */
    EQUILIBRIUM_PRICE_MESSAGE('Z', "Used when auctions occur; provides the changes in equilibrium price."),

    /**
     * Publishes order book Prices per Price level.
     */
    MARKET_BY_PRICE_MESSAGE('b', "Publishes order book Prices per Price level."),

    /**
     * Publishes Trade Statistics per Orderbook ID for the current Trading Day.
     */
    TRADE_STATISTICS_MESSAGE('I', "Publishes Trade Statistics per Orderbook ID for the current Trading Day."),

    /**
     * Publishes Reference Prices per Price Types.
     */
    REFERENCE_PRICE_MESSAGE('Q', "Publishes Reference Prices per Price Types."),

    /**
     * Used for sending index price information.
     */
    INDEX_MESSAGE('J', "Used for sending index price information."),

    /**
     * Publishes Open Interest.
     */
    OPEN_INTEREST_MESSAGE('h', "Publishes Open Interest."),

    /**
     * Publishes Trade Ticker.
     */
    TRADE_TICKER_MESSAGE('i', "Publishes Trade Ticker."),

    /**
     * Provides an update to the price limits or circuit breaker limits for an order book.
     */
    PRICE_LIMITS_MESSAGE('k', "Provides an update to the price limits or circuit breaker limits for an order book."),

    /**
     * Publishes Market Announcements for Order Books, Markets, Underlyings or Exchanges.
     */
    MARKET_ANNOUNCEMENT_MESSAGE('N', "Publishes Market Announcements for Order Books, Markets, Underlyings or Exchanges."),

    /**
     * Returns the current MDF sequence number to be used when connecting to the MDF feed (Glimpse).
     */
    END_OF_SNAPSHOT_MESSAGE('G', "Returns the current MDF sequence number to be used when connecting to the MDF feed (Glimpse).");

    private final char wire;

    private final String description;

    MessageType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<MessageType> fromWire(char wire) {
        return switch (wire) {
            case 'T' -> Optional.of(SECONDS_MESSAGE);
            case 'R' -> Optional.of(ORDER_BOOK_DIRECTORY_MESSAGE);
            case 'e' -> Optional.of(EXCHANGE_DIRECTORY_MESSAGE);
            case 'm' -> Optional.of(MARKET_DIRECTORY_MESSAGE);
            case 'M' -> Optional.of(COMBINATION_ORDER_BOOK_LEG_DIRECTORY_MESSAGE);
            case 'L' -> Optional.of(TICK_SIZE_TABLE_ENTRY_MESSAGE);
            case 'C' -> Optional.of(CORPORATE_ACTION_ENTRY_MESSAGE);
            case 'f' -> Optional.of(ORDER_BOOK_DIRECTORY_EXTENSION_MESSAGE);
            case 'S' -> Optional.of(SYSTEM_EVENT_MESSAGE);
            case 'O' -> Optional.of(ORDER_BOOK_STATE_MESSAGE);
            case 'B' -> Optional.of(BUSINESS_DATE_MESSAGE);
            case 'g' -> Optional.of(END_OF_RECOVERY_MESSAGE);
            case 't' -> Optional.of(INSTRUMENT_STATUS_MESSAGE);
            case 'Z' -> Optional.of(EQUILIBRIUM_PRICE_MESSAGE);
            case 'b' -> Optional.of(MARKET_BY_PRICE_MESSAGE);
            case 'I' -> Optional.of(TRADE_STATISTICS_MESSAGE);
            case 'Q' -> Optional.of(REFERENCE_PRICE_MESSAGE);
            case 'J' -> Optional.of(INDEX_MESSAGE);
            case 'h' -> Optional.of(OPEN_INTEREST_MESSAGE);
            case 'i' -> Optional.of(TRADE_TICKER_MESSAGE);
            case 'k' -> Optional.of(PRICE_LIMITS_MESSAGE);
            case 'N' -> Optional.of(MARKET_ANNOUNCEMENT_MESSAGE);
            case 'G' -> Optional.of(END_OF_SNAPSHOT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
