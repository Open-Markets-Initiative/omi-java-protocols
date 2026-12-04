package omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.enums;

import java.util.Optional;

/**
 * Single ASCII character identifying the sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Instructs feed recipients to clear all orders for the Cboe book in the specified symbol; sent in recovery events such as a data centre fail-over.
     */
    SYMBOL_CLEAR_MESSAGE('h', "Instructs feed recipients to clear all orders for the Cboe book in the specified symbol; sent in recovery events such as a data centre fail-over."),

    /**
     * Represents a newly accepted visible order on the Cboe book with a day-specific Order ID.
     */
    ADD_ORDER_MESSAGE('K', "Represents a newly accepted visible order on the Cboe book with a day-specific Order ID."),

    /**
     * Cboe European platform only. As Add Order Message but with longer Shares, Symbol and Price fields.
     */
    ADD_ORDER_MESSAGE_LONG_FORM('M', "Cboe European platform only. As Add Order Message but with longer Shares, Symbol and Price fields."),

    /**
     * Sent when a visible order on the Cboe book is executed in whole or in part at the original Add Order price.
     */
    ORDER_EXECUTED_MESSAGE('N', "Sent when a visible order on the Cboe book is executed in whole or in part at the original Add Order price."),

    /**
     * Cboe European platform only. As Order Executed Message but with a longer Executed Shares field.
     */
    ORDER_EXECUTED_MESSAGE_LONG_FORM('g', "Cboe European platform only. As Order Executed Message but with a longer Executed Shares field."),

    /**
     * Sent when a visible order on the Cboe book is cancelled in whole or in part.
     */
    ORDER_CANCEL_MESSAGE('F', "Sent when a visible order on the Cboe book is cancelled in whole or in part."),

    /**
     * Cboe European platform only. As Order Cancel Message but with a longer Cancelled Shares field.
     */
    ORDER_CANCEL_MESSAGE_LONG_FORM('G', "Cboe European platform only. As Order Cancel Message but with a longer Cancelled Shares field."),

    /**
     * Provides information about executions of non-displayed orders/shares and negotiated trades. Does not alter the book.
     */
    TRADE_MESSAGE('V', "Provides information about executions of non-displayed orders/shares and negotiated trades. Does not alter the book."),

    /**
     * Cboe European platform only. As Trade Message but with longer Shares and Price fields.
     */
    TRADE_MESSAGE_LONG_FORM('W', "Cboe European platform only. As Trade Message but with longer Shares and Price fields."),

    /**
     * Cboe European platform only. Extended details of trades reported to or executed by Cboe (e.g. privately negotiated trades brought on-exchange).
     */
    TRADE_MESSAGE_EXTENDED_FORM('v', "Cboe European platform only. Extended details of trades reported to or executed by Cboe (e.g. privately negotiated trades brought on-exchange)."),

    /**
     * Cboe European Trade Reporting Facility only. Trades reported to Cboe on a symbol not currently known, identified by ISIN and currency.
     */
    TRADE_MESSAGE_UNKNOWN_SYMBOL('w', "Cboe European Trade Reporting Facility only. Trades reported to Cboe on a symbol not currently known, identified by ISIN and currency."),

    /**
     * Indicates the current trading status of a security; sent whenever the status changes and for all Suspended securities before trading hours.
     */
    TRADING_STATUS_MESSAGE('a', "Indicates the current trading status of a security; sent whenever the status changes and for all Suspended securities before trading hours."),

    /**
     * Cboe European platform only. Disseminates statistics prices: opening, closing, high, low, previous close.
     */
    STATISTICS_MESSAGE('Y', "Cboe European platform only. Disseminates statistics prices: opening, closing, high, low, previous close."),

    /**
     * Disseminates indicative price and size information during auctions for Cboe auction-eligible securities.
     */
    AUCTION_UPDATE_MESSAGE('b', "Disseminates indicative price and size information during auctions for Cboe auction-eligible securities."),

    /**
     * Disseminates the results of an auction in a Cboe auction-eligible security.
     */
    AUCTION_SUMMARY_MESSAGE('f', "Disseminates the results of an auction in a Cboe auction-eligible security.");

    private final char wire;

    private final String description;

    SequencedMessageType(char wire, String description) {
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
    public static Optional<SequencedMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'h' -> Optional.of(SYMBOL_CLEAR_MESSAGE);
            case 'K' -> Optional.of(ADD_ORDER_MESSAGE);
            case 'M' -> Optional.of(ADD_ORDER_MESSAGE_LONG_FORM);
            case 'N' -> Optional.of(ORDER_EXECUTED_MESSAGE);
            case 'g' -> Optional.of(ORDER_EXECUTED_MESSAGE_LONG_FORM);
            case 'F' -> Optional.of(ORDER_CANCEL_MESSAGE);
            case 'G' -> Optional.of(ORDER_CANCEL_MESSAGE_LONG_FORM);
            case 'V' -> Optional.of(TRADE_MESSAGE);
            case 'W' -> Optional.of(TRADE_MESSAGE_LONG_FORM);
            case 'v' -> Optional.of(TRADE_MESSAGE_EXTENDED_FORM);
            case 'w' -> Optional.of(TRADE_MESSAGE_UNKNOWN_SYMBOL);
            case 'a' -> Optional.of(TRADING_STATUS_MESSAGE);
            case 'Y' -> Optional.of(STATISTICS_MESSAGE);
            case 'b' -> Optional.of(AUCTION_UPDATE_MESSAGE);
            case 'f' -> Optional.of(AUCTION_SUMMARY_MESSAGE);
            default -> Optional.empty();
        };
    }
}
