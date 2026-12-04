package omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.enums;

import java.util.Optional;

/**
 * Single ASCII character identifying the sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * The Symbol Clear message instructs feed recipients to clear all orders for the Cboe book in the specified symbol. This message will be sent at startup each day.
     */
    SYMBOL_CLEAR_MESSAGE('s', "The Symbol Clear message instructs feed recipients to clear all orders for the Cboe book in the specified symbol. This message will be sent at startup each day."),

    /**
     * An add order message represents a newly accepted visible order on the Cboe book. It includes a day-specific Order ID assigned by Cboe to the order.
     */
    ADD_ORDER_MESSAGE('A', "An add order message represents a newly accepted visible order on the Cboe book. It includes a day-specific Order ID assigned by Cboe to the order."),

    /**
     * Only used on the Cboe European platform. As Add Order Message above, but with longer fields for Shares, Price and Symbol.
     */
    ADD_ORDER_MESSAGE_LONG_FORM('c', "Only used on the Cboe European platform. As Add Order Message above, but with longer fields for Shares, Price and Symbol."),

    /**
     * The Expanded Add Order is used on the Cboe Europe TRF platform to provide visibility of Systematic Internalizer quotes. (SI Quotes are not executable via the TRF platform.)
     */
    ADD_ORDER_EXPANDED('t', "The Expanded Add Order is used on the Cboe Europe TRF platform to provide visibility of Systematic Internalizer quotes. (SI Quotes are not executable via the TRF platform.)"),

    /**
     * Order Executed Message
     */
    ORDER_EXECUTED_MESSAGE('E', "Order Executed Message"),

    /**
     * Only used on the Cboe European platform. As Order Executed Message above, but with a longer field for Executed Shares.
     */
    ORDER_EXECUTED_MESSAGE_LONG_FORM('e', "Only used on the Cboe European platform. As Order Executed Message above, but with a longer field for Executed Shares."),

    /**
     * Order Cancel Messages are sent when a visible order on the Cboe book is cancelled in whole or in part.
     */
    ORDER_CANCEL_MESSAGE('X', "Order Cancel Messages are sent when a visible order on the Cboe book is cancelled in whole or in part."),

    /**
     * Only used on the Cboe European platform. As Order Cancel Message above, but with a longer field for Cancelled Shares.
     */
    ORDER_CANCEL_MESSAGE_LONG_FORM('x', "Only used on the Cboe European platform. As Order Cancel Message above, but with a longer field for Cancelled Shares."),

    /**
     * Trade Message
     */
    TRADE_MESSAGE('P', "Trade Message"),

    /**
     * Only used on the Cboe European platform. As Trade Message above, but with longer fields for Shares and Price.
     */
    TRADE_MESSAGE_LONG_FORM('q', "Only used on the Cboe European platform. As Trade Message above, but with longer fields for Shares and Price."),

    /**
     * Only used on the Cboe European platform. This provides extended details of trades reported to or executed by Cboe.
     */
    TRADE_MESSAGE_EXTENDED_FORM('O', "Only used on the Cboe European platform. This provides extended details of trades reported to or executed by Cboe."),

    /**
     * Only used on the Cboe European Trade Reporting Facility. This provides details of trades reported to Cboe, but traded on a symbol not currently known to Cboe.
     */
    TRADE_MESSAGE_UNKNOWN_SYMBOL('k', "Only used on the Cboe European Trade Reporting Facility. This provides details of trades reported to Cboe, but traded on a symbol not currently known to Cboe."),

    /**
     * The Trading Status Message is used to indicate the current trading status of a security. A Trading Status Message will be sent whenever a security's trading status changes.
     */
    TRADING_STATUS_MESSAGE('H', "The Trading Status Message is used to indicate the current trading status of a security. A Trading Status Message will be sent whenever a security's trading status changes."),

    /**
     * Only used on the Cboe European platform. The Statistics Message is used to disseminate the statistics prices: opening, closing, high, low.
     */
    STATISTICS_MESSAGE('Z', "Only used on the Cboe European platform. The Statistics Message is used to disseminate the statistics prices: opening, closing, high, low."),

    /**
     * Auction Update messages are used to disseminate indicative price and size information during auctions for Cboe auction eligible securities. For Opening and Closing auctions, Auction Update messages are published periodically during the call and extension phases of the auction process.
     */
    AUCTION_UPDATE_MESSAGE('l', "Auction Update messages are used to disseminate indicative price and size information during auctions for Cboe auction eligible securities. For Opening and Closing auctions, Auction Update messages are published periodically during the call and extension phases of the auction process."),

    /**
     * Auction Summary messages are used to disseminate the results of an auction in a Cboe auction eligible security.
     */
    AUCTION_SUMMARY_MESSAGE('j', "Auction Summary messages are used to disseminate the results of an auction in a Cboe auction eligible security.");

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
            case 's' -> Optional.of(SYMBOL_CLEAR_MESSAGE);
            case 'A' -> Optional.of(ADD_ORDER_MESSAGE);
            case 'c' -> Optional.of(ADD_ORDER_MESSAGE_LONG_FORM);
            case 't' -> Optional.of(ADD_ORDER_EXPANDED);
            case 'E' -> Optional.of(ORDER_EXECUTED_MESSAGE);
            case 'e' -> Optional.of(ORDER_EXECUTED_MESSAGE_LONG_FORM);
            case 'X' -> Optional.of(ORDER_CANCEL_MESSAGE);
            case 'x' -> Optional.of(ORDER_CANCEL_MESSAGE_LONG_FORM);
            case 'P' -> Optional.of(TRADE_MESSAGE);
            case 'q' -> Optional.of(TRADE_MESSAGE_LONG_FORM);
            case 'O' -> Optional.of(TRADE_MESSAGE_EXTENDED_FORM);
            case 'k' -> Optional.of(TRADE_MESSAGE_UNKNOWN_SYMBOL);
            case 'H' -> Optional.of(TRADING_STATUS_MESSAGE);
            case 'Z' -> Optional.of(STATISTICS_MESSAGE);
            case 'l' -> Optional.of(AUCTION_UPDATE_MESSAGE);
            case 'j' -> Optional.of(AUCTION_SUMMARY_MESSAGE);
            default -> Optional.empty();
        };
    }
}
