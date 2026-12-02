package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * This message is sent every second for which at least one PHLX Depth message is being generated.
     */
    SECONDS_MESSAGE('T'),

    /**
     * The system event message type is used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * This message indicates the base reference number to which all the order/quote/trade reference number deltas must be added to obtain the absolute order/quote PHLX reference number.
     */
    BASE_REFERENCE_MESSAGE('L'),

    /**
     * At the start of each trading day, the options system disseminates option symbol directory messages for all active option symbols in the PHLX ® options system.
     */
    OPTION_DIRECTORY_MESSAGE('R'),

    /**
     * The options system uses this administrative message to indicate the current trading status of an index or equity option within the PHLX Options Market.
     */
    TRADING_ACTION_MESSAGE('H'),

    /**
     * The options system plans to disseminate the Option Open Message for each option as soon as the opening is completed. Upon receipt of the open state message, firms should be advised that the option denoted in the message is now available for auto execution within the PHLX ® Options Market System. Upon receipt of the closed state message, firms should be advised that the option is no longer eligible for auto-execution within the Options Market System.
     */
    SECURITY_OPEN_MESSAGE('O'),

    /**
     * An Add Order Message indicates that a new order has been accepted by the options system and was added to the displayable book. The message includes a day-unique Order Reference Number used by options system to track the order.
     */
    ADD_ORDER_SHORT_MESSAGE('a'),

    /**
     * An Add Order Message indicates that a new order has been accepted by the options system and was added to the displayable book. The message includes a day-unique Order Reference Number used by options system to track the order.
     */
    ADD_ORDER_LONG_MESSAGE('A'),

    /**
     * An Add Quote Message indicates that a new quote has been accepted by the PHLX ® options system and was added to the displayable book. The message includes a unique Bid/Ask Reference Numbers used by the options system to track the quote.
     */
    ADD_QUOTE_SHORT_MESSAGE('j'),

    /**
     * An Add Quote Message indicates that a new quote has been accepted by the PHLX ® options system and was added to the displayable book. The message includes a unique Bid/Ask Reference Numbers used by the options system to track the quote.
     */
    ADD_QUOTE_LONG_MESSAGE('J'),

    /**
     * This message is sent whenever a Side order is executed in whole or in part. It is possible to receive several Single Side Executed Messages for the same Side order if that Side order is executed in several parts. The multiple Single Side Executed Messages on the same order are cumulative. By combining the executions received separately via two types of Single Side Executed Messages and Trade Messages, it is possible to build a complete view of all non-auction executions that happen on PHLX ®. Auction execution information is available in one bulk print via the Auction Trade Message.
     */
    SINGLE_SIDE_EXECUTED_MESSAGE('E'),

    /**
     * This message is sent whenever an incoming Side order is executed against the book in whole or in part at a price different from the initial display price. Since the execution price is different than the display price of the original Add/Replace, the options system includes a price field within this execution message. It is possible to receive multiple Single Side Executed and Single Side Executed with Price messages for the same Side order if that Side order is executed in several parts. The multiple Single Side Executed messages on the same Side order are cumulative.
     */
    SINGLE_SIDE_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * This message is sent whenever an order or a side of a quote on the book is modified as a result of a partial cancellation.
     */
    SINGLE_SIDE_CANCEL_MESSAGE('X'),

    /**
     * This message is sent whenever one side of a quote on the book is replaced. The replacement has a new reference number and replaces the prior reference number.
     */
    SINGLE_SIDE_REPLACE_SHORT_MESSAGE('u'),

    /**
     * This message is sent whenever one side of a quote on the book is replaced. The replacement has a new reference number and replaces the prior reference number.
     */
    SINGLE_SIDE_REPLACE_LONG_MESSAGE('U'),

    /**
     * This message is sent whenever an order on the book is replaced. The replacement has a new reference number and replaces the prior reference number.
     */
    ORDER_REPLACE_SHORT_MESSAGE('v'),

    /**
     * This message is sent whenever an order on the book is replaced. The replacement has a new reference number and replaces the prior reference number.
     */
    ORDER_REPLACE_LONG_MESSAGE('V'),

    /**
     * The message is sent when an order or a side of a quote is being cancelled. All remaining contracts are no longer accessible so the side should be removed from the book.
     */
    SINGLE_SIDE_DELETE_MESSAGE('D'),

    /**
     * This message is sent whenever an order or a side of a quote is being updated for price and (or) contracts. The reference number associated with the order quote is unchanged.
     */
    SINGLE_SIDE_UPDATE_MESSAGE('G'),

    /**
     * This message is sent whenever a quote on the book is replaced. The replaced quote has new reference numbers on both sides.
     */
    QUOTE_REPLACE_SHORT_MESSAGE('k'),

    /**
     * This message is sent whenever a quote on the book is replaced. The replaced quote has new reference numbers on both sides.
     */
    QUOTE_REPLACE_LONG_MESSAGE('K'),

    /**
     * The message is sent when a single quote is being cancelled. All remaining contracts are no longer accessible so the quote should be removed from the book.
     */
    QUOTE_DELETE_MESSAGE('Y'),

    /**
     * This message contains a block of Single Side Deletes. Each reference number inside the block represents an order or a side of a quote that is being cancelled. All remaining contracts are no longer accessible so the side should be removed from the book.
     */
    BLOCK_DELETE_MESSAGE('Z'),

    /**
     * This Options Trade Message is designed to provide execution details for match events involving non-displayable order types and Complex orders. (Note: There is a separate message for Option auction events.)
     */
    NON_AUCTION_OPTIONS_TRADE_MESSAGE('P'),

    /**
     * Options Auction Trade message is sent for every option when an auction in that option is completed. The message indicates the bulk volume associated with the auction event.
     */
    OPTIONS_CROSS_TRADE_MESSAGE('Q'),

    /**
     * The Broken Trade Message is sent whenever an execution on PHLX ® is broken. An execution may be broken if it is found to be “clearly erroneous” pursuant to PHLX ® Clearly Erroneous Policy. A trade break is final; once a trade is broken, it cannot be reinstated.
     */
    BROKEN_TRADE_ORDER_EXECUTED_MESSAGE('B'),

    /**
     * This message is also sent as notification that there is an exposed buy (sell) order available for execution at the National Best Offer (Bid).
     */
    AUCTION_NOTIFICATION_MESSAGE('I'),

    /**
     * The End of replay Sequence message reflects the sequence number at the time replay of existing messages is complete. The firms can then use this sequence number to resume on the real time Mold channel. Only for SoupBINTCP.
     */
    END_OF_REPLAY_SEQUENCE_MESSAGE('M');

    private static final SequencedMessageType[] BY_WIRE = new SequencedMessageType[256];

    static {
        for (SequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SequencedMessageType(char wire) {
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
    public static SequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
