package omi.tmx.tsxalpha.quantumfeedlevel2.xmt.v2_2.enums;

import java.util.Optional;

/**
 * Msg Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MsgType {

    /**
     * The Heartbeat message is sent by either side during idle periods for the opposite side to detect whether the session is still alive.
     */
    HEARTBEAT('0', "The Heartbeat message is sent by either side during idle periods for the opposite side to detect whether the session is still alive."),

    /**
     * Symbol Status messages contain information regarding equity, debenture, or trading Instruments for the current trading day for Alpha and Alpha X/ DRK. One message is disseminated for each valid symbol at the beginning of each trading day.
     */
    SYMBOL_STATUS_MESSAGE('J', "Symbol Status messages contain information regarding equity, debenture, or trading Instruments for the current trading day for Alpha and Alpha X/ DRK. One message is disseminated for each valid symbol at the beginning of each trading day."),

    /**
     * An Order Book message provides public information for all open non-terms orders in the market at the start of day. One message is disseminated for each valid non-terms order at the beginning of each trading day. Feed clients can use the Order Book message to initialize their order book for the current trading day.
     */
    ORDER_BOOK_MESSAGE('G', "An Order Book message provides public information for all open non-terms orders in the market at the start of day. One message is disseminated for each valid non-terms order at the beginning of each trading day. Feed clients can use the Order Book message to initialize their order book for the current trading day."),

    /**
     * A Market State Update message is disseminated each time a notice of a market state change or a trading session change is sent from the Trading Engine
     */
    MARKET_STATE_UPDATE_MESSAGE('E', "A Market State Update message is disseminated each time a notice of a market state change or a trading session change is sent from the Trading Engine"),

    /**
     * An Order Booked message is disseminated in response to a new non-terms order being entered into the trading system
     */
    ORDER_BOOKED_MESSAGE('P', "An Order Booked message is disseminated in response to a new non-terms order being entered into the trading system"),

    /**
     * An Order Cancelled message is disseminated if a non-terms order is cancelled
     */
    ORDER_CANCELLED_MESSAGE('Q', "An Order Cancelled message is disseminated if a non-terms order is cancelled"),

    /**
     * An Order Price-Time Assigned message is disseminated when a new Price or Time is assigned to a non-terms order
     */
    ORDER_PRICE_TIME_ASSIGNED_MESSAGE('R', "An Order Price-Time Assigned message is disseminated when a new Price or Time is assigned to a non-terms order"),

    /**
     * A Stock Status notification is disseminated in response to a change in stock status from the Trading Engine
     */
    STOCK_STATUS_MESSAGE('I', "A Stock Status notification is disseminated in response to a change in stock status from the Trading Engine"),

    /**
     * A Trade Report is generated when a trade occurs that has no settlement terms.
     */
    TRADE_REPORT_MESSAGE('S', "A Trade Report is generated when a trade occurs that has no settlement terms."),

    /**
     * A Trade Report – Terms is generated when a trade occurs that has settlement terms.
     */
    TRADE_REPORT_TERMS_MESSAGE('p', "A Trade Report \u2013 Terms is generated when a trade occurs that has settlement terms."),

    /**
     * A Trade Cancelled message is generated when a trade with no settlement terms is cancelled.
     */
    TRADE_CANCELLED_MESSAGE('T', "A Trade Cancelled message is generated when a trade with no settlement terms is cancelled."),

    /**
     * A Trade Cancelled – Terms message is generated when a trade with settlement terms is cancelled.
     */
    TRADE_CANCELLED_TERMS_MESSAGE('q', "A Trade Cancelled \u2013 Terms message is generated when a trade with settlement terms is cancelled."),

    /**
     * A Trade Correction message is generated when a trade with no settlement terms is corrected
     */
    TRADE_CORRECTION_MESSAGE('U', "A Trade Correction message is generated when a trade with no settlement terms is corrected"),

    /**
     * A Trade Correction – Terms message is generated when a trade with settlement terms is corrected.
     */
    TRADE_CORRECTION_TERMS_MESSAGE('r', "A Trade Correction \u2013 Terms message is generated when a trade with settlement terms is corrected.");

    private final char wire;

    private final String description;

    MsgType(char wire, String description) {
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
    public static Optional<MsgType> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(HEARTBEAT);
            case 'J' -> Optional.of(SYMBOL_STATUS_MESSAGE);
            case 'G' -> Optional.of(ORDER_BOOK_MESSAGE);
            case 'E' -> Optional.of(MARKET_STATE_UPDATE_MESSAGE);
            case 'P' -> Optional.of(ORDER_BOOKED_MESSAGE);
            case 'Q' -> Optional.of(ORDER_CANCELLED_MESSAGE);
            case 'R' -> Optional.of(ORDER_PRICE_TIME_ASSIGNED_MESSAGE);
            case 'I' -> Optional.of(STOCK_STATUS_MESSAGE);
            case 'S' -> Optional.of(TRADE_REPORT_MESSAGE);
            case 'p' -> Optional.of(TRADE_REPORT_TERMS_MESSAGE);
            case 'T' -> Optional.of(TRADE_CANCELLED_MESSAGE);
            case 'q' -> Optional.of(TRADE_CANCELLED_TERMS_MESSAGE);
            case 'U' -> Optional.of(TRADE_CORRECTION_MESSAGE);
            case 'r' -> Optional.of(TRADE_CORRECTION_TERMS_MESSAGE);
            default -> Optional.empty();
        };
    }
}
