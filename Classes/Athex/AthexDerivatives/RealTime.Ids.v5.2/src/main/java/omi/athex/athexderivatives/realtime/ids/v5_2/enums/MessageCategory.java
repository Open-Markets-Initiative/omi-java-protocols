package omi.athex.athexderivatives.realtime.ids.v5_2.enums;

import java.util.Optional;

/**
 * Identifies the category of the transmitted message, and selects the Message Text that follows the header
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageCategory {

    /**
     * System specific information the Ids provides to Data Vendors, of one of four types
     */
    CONTROL_MESSAGE('K', "System specific information the Ids provides to Data Vendors, of one of four types"),

    /**
     * Transmitted when an instrument trade occurs in the trading platform or the clearing system
     */
    TRADE_MESSAGE('A', "Transmitted when an instrument trade occurs in the trading platform or the clearing system"),

    /**
     * Transmitted when at least one side of the supported Quote levels for the given instrument becomes changed. The Ids will not send a Quote level that contains no data
     */
    QUOTE_MESSAGE('B', "Transmitted when at least one side of the supported Quote levels for the given instrument becomes changed. The Ids will not send a Quote level that contains no data"),

    /**
     * Transmitted every time the trading platform calculates the price of a given index
     */
    INDEX_MESSAGE('C', "Transmitted every time the trading platform calculates the price of a given index"),

    /**
     * Transmitted for each instrument right after the corresponding market status changes to End of Day
     */
    INSTRUMENT_SUMMARY_MESSAGE('G', "Transmitted for each instrument right after the corresponding market status changes to End of Day"),

    /**
     * Transmitted when an instrument trade cancellation occurs in the trading platform or clearing system
     */
    CANCELLED_TRADE_MESSAGE('I', "Transmitted when an instrument trade cancellation occurs in the trading platform or clearing system"),

    /**
     * Transmitted for every instrument whose closing price has been calculated by the trading platform, and again whenever the trading platform recalculates one
     */
    CLOSING_PRICE_MESSAGE('L', "Transmitted for every instrument whose closing price has been calculated by the trading platform, and again whenever the trading platform recalculates one"),

    /**
     * Transmitted whenever the trading platform calculates a Projected Auction, Auction Open or Projected Close price for the instrument
     */
    PROJECTED_AUCTION_AUCTION_OPEN_PROJECTED_CLOSE_PRICE_MESSAGE('M', "Transmitted whenever the trading platform calculates a Projected Auction, Auction Open or Projected Close price for the instrument"),

    /**
     * Transmitted at the beginning of the trading day, and whenever the static High and Low limits for the given instrument change
     */
    HIGH_LOW_LIMIT_MODIFICATION_MESSAGE('N', "Transmitted at the beginning of the trading day, and whenever the static High and Low limits for the given instrument change"),

    /**
     * Transmitted at the beginning of the trading day, and whenever the instrument changes its trading phase or its status
     */
    INSTRUMENT_STATE_MESSAGE('O', "Transmitted at the beginning of the trading day, and whenever the instrument changes its trading phase or its status"),

    /**
     * Transmitted whenever the market changes its status
     */
    MARKET_STATUS_MESSAGE('P', "Transmitted whenever the market changes its status"),

    /**
     * Transmitted at the beginning of the trading session for an order whose lifetime spans multiple days, when a new order is entered in the trading platform, and when an already placed order is changed. It is not transmitted for Combinations
     */
    ORDER_MESSAGE('Q', "Transmitted at the beginning of the trading session for an order whose lifetime spans multiple days, when a new order is entered in the trading platform, and when an already placed order is changed. It is not transmitted for Combinations"),

    /**
     * Transmitted whenever an order is cancelled. It is not transmitted for Combinations
     */
    CANCELLED_ORDER_MESSAGE('R', "Transmitted whenever an order is cancelled. It is not transmitted for Combinations"),

    /**
     * Transmitted with no predefined triggering event
     */
    EXCHANGE_NOTIFICATIONS_MESSAGE('S', "Transmitted with no predefined triggering event");

    private final char wire;

    private final String description;

    MessageCategory(char wire, String description) {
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
    public static Optional<MessageCategory> fromWire(char wire) {
        return switch (wire) {
            case 'K' -> Optional.of(CONTROL_MESSAGE);
            case 'A' -> Optional.of(TRADE_MESSAGE);
            case 'B' -> Optional.of(QUOTE_MESSAGE);
            case 'C' -> Optional.of(INDEX_MESSAGE);
            case 'G' -> Optional.of(INSTRUMENT_SUMMARY_MESSAGE);
            case 'I' -> Optional.of(CANCELLED_TRADE_MESSAGE);
            case 'L' -> Optional.of(CLOSING_PRICE_MESSAGE);
            case 'M' -> Optional.of(PROJECTED_AUCTION_AUCTION_OPEN_PROJECTED_CLOSE_PRICE_MESSAGE);
            case 'N' -> Optional.of(HIGH_LOW_LIMIT_MODIFICATION_MESSAGE);
            case 'O' -> Optional.of(INSTRUMENT_STATE_MESSAGE);
            case 'P' -> Optional.of(MARKET_STATUS_MESSAGE);
            case 'Q' -> Optional.of(ORDER_MESSAGE);
            case 'R' -> Optional.of(CANCELLED_ORDER_MESSAGE);
            case 'S' -> Optional.of(EXCHANGE_NOTIFICATIONS_MESSAGE);
            default -> Optional.empty();
        };
    }
}
