package omi.nasdaq.nomoptions.itto.itch.v3_2.enums;

import java.util.Optional;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Sent every second for which at least one ITTO message is being generated. For bandwidth efficiency the timestamp is separated into this standalone Seconds message and a Nanoseconds portion carried by every other message.
     */
    SECONDS_MESSAGE('T', "Sent every second for which at least one ITTO message is being generated. For bandwidth efficiency the timestamp is separated into this standalone Seconds message and a Nanoseconds portion carried by every other message."),

    /**
     * The system event message type is used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S', "The system event message type is used to signal a market or data feed handler event."),

    /**
     * Indicates the base reference number to which all the order, quote and trade reference number deltas must be added to obtain the absolute order or quote Nasdaq reference number. Sent prior to any order, quote and trade messages.
     */
    BASE_REFERENCE_MESSAGE('L', "Indicates the base reference number to which all the order, quote and trade reference number deltas must be added to obtain the absolute order or quote Nasdaq reference number. Sent prior to any order, quote and trade messages."),

    /**
     * At the start of each trading day, Nasdaq disseminates options symbol directory messages for all active options symbols in the Nasdaq option system. Intra-day updates are sent as they occur; for a given Option Id the canonical information is invariant.
     */
    OPTIONS_DIRECTORY_MESSAGE('R', "At the start of each trading day, Nasdaq disseminates options symbol directory messages for all active options symbols in the Nasdaq option system. Intra-day updates are sent as they occur; for a given Option Id the canonical information is invariant."),

    /**
     * Nasdaq uses this administrative message to indicate the current trading status of an index or equity option within the Nasdaq Options Market. Prior to the start of system hours Nasdaq sends a Trading Action spin carrying T (Trading Resumption) for every contract eligible for trading; an option absent from the spin should be treated as halted.
     */
    OPTIONS_TRADING_ACTION_MESSAGE('H', "Nasdaq uses this administrative message to indicate the current trading status of an index or equity option within the Nasdaq Options Market. Prior to the start of system hours Nasdaq sends a Trading Action spin carrying T (Trading Resumption) for every contract eligible for trading; an option absent from the spin should be treated as halted."),

    /**
     * Disseminated for each option as soon as the opening is completed. On the open state the option is available for auto execution within the Nasdaq Options Market System; on the closed state it is no longer eligible. Recipients should continue to process the Trading Action spin, which this message does not override.
     */
    OPTION_OPEN_MESSAGE('O', "Disseminated for each option as soon as the opening is completed. On the open state the option is available for auto execution within the Nasdaq Options Market System; on the closed state it is no longer eligible. Recipients should continue to process the Trading Action spin, which this message does not override."),

    /**
     * Indicates that a new order has been accepted by the Nasdaq Option system and was added to the displayable book, carrying a day unique Order Reference Number. The short form of the message, published for bandwidth efficiency.
     */
    ADD_ORDER_MESSAGE_SHORT_FORM('a', "Indicates that a new order has been accepted by the Nasdaq Option system and was added to the displayable book, carrying a day unique Order Reference Number. The short form of the message, published for bandwidth efficiency."),

    /**
     * Indicates that a new order has been accepted by the Nasdaq Option system and was added to the displayable book, carrying a day unique Order Reference Number. The long form of the message, with four byte price and volume.
     */
    ADD_ORDER_MESSAGE_LONG_FORM('A', "Indicates that a new order has been accepted by the Nasdaq Option system and was added to the displayable book, carrying a day unique Order Reference Number. The long form of the message, with four byte price and volume."),

    /**
     * Indicates that a new quote has been accepted by the Nasdaq Option system and was added to the displayable book, carrying unique Bid and Ask Reference Numbers. The short form of the message, published for bandwidth efficiency.
     */
    ADD_QUOTE_MESSAGE_SHORT_FORM('j', "Indicates that a new quote has been accepted by the Nasdaq Option system and was added to the displayable book, carrying unique Bid and Ask Reference Numbers. The short form of the message, published for bandwidth efficiency."),

    /**
     * Indicates that a new quote has been accepted by the Nasdaq Option system and was added to the displayable book, carrying unique Bid and Ask Reference Numbers. The long form of the message, with four byte prices and sizes.
     */
    ADD_QUOTE_MESSAGE_LONG_FORM('J', "Indicates that a new quote has been accepted by the Nasdaq Option system and was added to the displayable book, carrying unique Bid and Ask Reference Numbers. The long form of the message, with four byte prices and sizes."),

    /**
     * Sent whenever a Side order, an order or one side of a quote, is executed in whole or in part. Several of these messages may be received for the same Side order when it is executed in several parts, and they are cumulative.
     */
    SINGLE_SIDE_EXECUTED_MESSAGE('E', "Sent whenever a Side order, an order or one side of a quote, is executed in whole or in part. Several of these messages may be received for the same Side order when it is executed in several parts, and they are cumulative."),

    /**
     * Sent whenever an incoming Side order is executed against the book in whole or in part at a price different from the initial display price, so the execution price is carried in the message.
     */
    SINGLE_SIDE_EXECUTED_WITH_PRICE_MESSAGE('C', "Sent whenever an incoming Side order is executed against the book in whole or in part at a price different from the initial display price, so the execution price is carried in the message."),

    /**
     * Sent whenever an order on the book is modified as a result of a partial cancellation.
     */
    ORDER_CANCEL_MESSAGE('X', "Sent whenever an order on the book is modified as a result of a partial cancellation."),

    /**
     * Sent whenever an order or one side of a quote on the book is replaced. The replacement has a new sequence number and replaces the prior sequence number. The short form of the message, published for bandwidth efficiency.
     */
    SINGLE_SIDE_REPLACE_MESSAGE_SHORT_FORM('u', "Sent whenever an order or one side of a quote on the book is replaced. The replacement has a new sequence number and replaces the prior sequence number. The short form of the message, published for bandwidth efficiency."),

    /**
     * Sent whenever an order or one side of a quote on the book is replaced. The replacement has a new sequence number and replaces the prior sequence number. The long form of the message, with four byte price and volume.
     */
    SINGLE_SIDE_REPLACE_MESSAGE_LONG_FORM('U', "Sent whenever an order or one side of a quote on the book is replaced. The replacement has a new sequence number and replaces the prior sequence number. The long form of the message, with four byte price and volume."),

    /**
     * Sent when an order or a side of a quote is being cancelled. All remaining contracts are no longer accessible so the side should be removed from the book.
     */
    SINGLE_SIDE_DELETE_MESSAGE('D', "Sent when an order or a side of a quote is being cancelled. All remaining contracts are no longer accessible so the side should be removed from the book."),

    /**
     * Sent whenever an order or a side of a quote is being updated for price and or contracts. The reference number associated with the order or quote is unchanged and it retains its priority on the book.
     */
    SINGLE_SIDE_UPDATE_MESSAGE('G', "Sent whenever an order or a side of a quote is being updated for price and or contracts. The reference number associated with the order or quote is unchanged and it retains its priority on the book."),

    /**
     * Sent whenever a quote on the book is replaced. The replaced quote has new sequence numbers on both sides, replacing the prior sequence numbers. The short form of the message, published for bandwidth efficiency.
     */
    QUOTE_REPLACE_MESSAGE_SHORT_FORM('k', "Sent whenever a quote on the book is replaced. The replaced quote has new sequence numbers on both sides, replacing the prior sequence numbers. The short form of the message, published for bandwidth efficiency."),

    /**
     * Sent whenever a quote on the book is replaced. The replaced quote has new sequence numbers on both sides, replacing the prior sequence numbers. The long form of the message, with four byte prices and sizes.
     */
    QUOTE_REPLACE_MESSAGE_LONG_FORM('K', "Sent whenever a quote on the book is replaced. The replaced quote has new sequence numbers on both sides, replacing the prior sequence numbers. The long form of the message, with four byte prices and sizes."),

    /**
     * Sent when a single quote is being cancelled. All remaining contracts are no longer accessible so the quote should be removed from the book.
     */
    QUOTE_DELETE_MESSAGE('Y', "Sent when a single quote is being cancelled. All remaining contracts are no longer accessible so the quote should be removed from the book."),

    /**
     * Contains a block of Single Side Deletes. Each reference number inside the block represents an order or a side of a quote that is being cancelled; all remaining contracts are no longer accessible so the side should be removed from the book.
     */
    BLOCK_SINGLE_SIDE_DELETE_MESSAGE('Z', "Contains a block of Single Side Deletes. Each reference number inside the block represents an order or a side of a quote that is being cancelled; all remaining contracts are no longer accessible so the side should be removed from the book."),

    /**
     * Provides execution details for normal match events involving non displayable order types, for which no Add Order or Add Quote message is generated. Auction events are reported separately by the Options Cross Trade message.
     */
    OPTIONS_TRADE_NON_AUCTION_MESSAGE('P', "Provides execution details for normal match events involving non displayable order types, for which no Add Order or Add Quote message is generated. Auction events are reported separately by the Options Cross Trade message."),

    /**
     * Sent for every option when an auction in that option is completed, indicating the bulk volume associated with the auction event. Also used to report all executions within a price improvement (PRISM) auction. To avoid double counting of auction volume, firms should not include transactions marked as auction trades.
     */
    OPTIONS_CROSS_TRADE_MESSAGE('Q', "Sent for every option when an auction in that option is completed, indicating the bulk volume associated with the auction event. Also used to report all executions within a price improvement (PRISM) auction. To avoid double counting of auction volume, firms should not include transactions marked as auction trades."),

    /**
     * Sent whenever an execution on Nasdaq is broken, which may happen if it is found to be clearly erroneous pursuant to the Nasdaq Clearly Erroneous Policy. A trade break is final; once a trade is broken it cannot be reinstated.
     */
    BROKEN_TRADE_OR_ORDER_EXECUTION_MESSAGE('B', "Sent whenever an execution on Nasdaq is broken, which may happen if it is found to be clearly erroneous pursuant to the Nasdaq Clearly Erroneous Policy. A trade break is final; once a trade is broken it cannot be reinstated."),

    /**
     * Nasdaq disseminates Net Order Imbalance Indicator data at five second intervals in the minutes leading up to the Nasdaq Opening Auction events, and for price improvement (PRISM) auctions.
     */
    NET_ORDER_IMBALANCE_INDICATOR_MESSAGE('I', "Nasdaq disseminates Net Order Imbalance Indicator data at five second intervals in the minutes leading up to the Nasdaq Opening Auction events, and for price improvement (PRISM) auctions.");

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
            case 'T' -> Optional.of(SECONDS_MESSAGE);
            case 'S' -> Optional.of(SYSTEM_EVENT_MESSAGE);
            case 'L' -> Optional.of(BASE_REFERENCE_MESSAGE);
            case 'R' -> Optional.of(OPTIONS_DIRECTORY_MESSAGE);
            case 'H' -> Optional.of(OPTIONS_TRADING_ACTION_MESSAGE);
            case 'O' -> Optional.of(OPTION_OPEN_MESSAGE);
            case 'a' -> Optional.of(ADD_ORDER_MESSAGE_SHORT_FORM);
            case 'A' -> Optional.of(ADD_ORDER_MESSAGE_LONG_FORM);
            case 'j' -> Optional.of(ADD_QUOTE_MESSAGE_SHORT_FORM);
            case 'J' -> Optional.of(ADD_QUOTE_MESSAGE_LONG_FORM);
            case 'E' -> Optional.of(SINGLE_SIDE_EXECUTED_MESSAGE);
            case 'C' -> Optional.of(SINGLE_SIDE_EXECUTED_WITH_PRICE_MESSAGE);
            case 'X' -> Optional.of(ORDER_CANCEL_MESSAGE);
            case 'u' -> Optional.of(SINGLE_SIDE_REPLACE_MESSAGE_SHORT_FORM);
            case 'U' -> Optional.of(SINGLE_SIDE_REPLACE_MESSAGE_LONG_FORM);
            case 'D' -> Optional.of(SINGLE_SIDE_DELETE_MESSAGE);
            case 'G' -> Optional.of(SINGLE_SIDE_UPDATE_MESSAGE);
            case 'k' -> Optional.of(QUOTE_REPLACE_MESSAGE_SHORT_FORM);
            case 'K' -> Optional.of(QUOTE_REPLACE_MESSAGE_LONG_FORM);
            case 'Y' -> Optional.of(QUOTE_DELETE_MESSAGE);
            case 'Z' -> Optional.of(BLOCK_SINGLE_SIDE_DELETE_MESSAGE);
            case 'P' -> Optional.of(OPTIONS_TRADE_NON_AUCTION_MESSAGE);
            case 'Q' -> Optional.of(OPTIONS_CROSS_TRADE_MESSAGE);
            case 'B' -> Optional.of(BROKEN_TRADE_OR_ORDER_EXECUTION_MESSAGE);
            case 'I' -> Optional.of(NET_ORDER_IMBALANCE_INDICATOR_MESSAGE);
            default -> Optional.empty();
        };
    }
}
