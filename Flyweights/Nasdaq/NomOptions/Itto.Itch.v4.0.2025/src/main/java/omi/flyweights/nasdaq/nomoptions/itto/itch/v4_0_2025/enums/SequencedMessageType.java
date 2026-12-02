package omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * The system event message type is used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * At the start of each trading day, NASDAQ disseminates options symbol directory messages for all active options symbols in the NASDAQ option system.
     */
    OPTIONS_DIRECTORY_MESSAGE('R'),

    /**
     * After the start of system hours, NASDAQ will use the Trading Action message to relay changes in trading status for an individual option. Messages will be sent when an option is halted, is released for quotation, released for trading, or temporarily suspended for trading on the buy or sell side.
     */
    TRADING_ACTION_MESSAGE('H'),

    /**
     * NASDAQ plans to disseminate the Option Open Message for each option as soon as the opening is completed. Upon receipt of the open state message, firms should be advised that the option denoted in the message is now available for auto execution within the NASDAQ Options Market System. Upon receipt of the closed state message, firms should be advised that the option is no longer eligible for auto-execution within the NASDAQ Options Market System.
     */
    SECURITY_OPEN_MESSAGE('O'),

    /**
     * For bandwidth efficiency reasons, this message can be published in either short or long format.
     */
    ADD_ORDER_MESSAGE_SHORT_MESSAGE_FORM('a'),

    /**
     * For bandwidth efficiency reasons, this message can be published in either short or long format.
     */
    ADD_ORDER_MESSAGE_LONG_FORM_MESSAGE('A'),

    /**
     * For bandwidth efficiency reasons, this message can be published in either short or long format.
     */
    ADD_QUOTE_MESSAGE_SHORT_FORM_MESSAGE('j'),

    /**
     * For bandwidth efficiency reasons, this message can be published in either short or long format.
     */
    ADD_QUOTE_MESSAGE_LONG_FORM_MESSAGE('J'),

    /**
     * This message is sent whenever a Side order is executed in whole or in part. It is possible to receive several Single Side Executed Messages for the same Side order if that Side order is executed in several parts. The multiple Single Side Executed Messages on the same order are cumulative. By combining the executions received separately via two types of Single Side Executed Messages and Trade Messages, it is possible to build a complete view of all non-auction executions that happen on NASDAQ. Auction execution information is available in one bulk print via the Auction Trade Message.
     */
    SINGLE_SIDE_EXECUTED_MESSAGE('E'),

    /**
     * These executions may be marked as non-printable. If the execution is marked as non-printed, it means that the contracts will be included into a later bulk print (e.g., in the case of auction executions). If a firm is looking to use the ITTO data in time-and-sales displays or volume calculations, NASDAQ recommends that firms ignore messages marked as non-printable to prevent double counting.
     */
    SINGLE_SIDE_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * This message is sent whenever an order on the book is modified as a result of a partial cancellation.
     */
    ORDER_CANCEL_MESSAGE('X'),

    /**
     * This message is sent whenever an order or one side of a quote on the book is replaced. The replacement has a new sequence number and replaces the prior sequence number.
     */
    SINGLE_SIDE_REPLACE_MESSAGE_SHORT_FORM('u'),

    /**
     * This message is sent whenever an order or one side of a quote on the book is replaced. The replacement has a new sequence number and replaces the prior sequence number.
     */
    SINGLE_SIDE_REPLACE_MESSAGE_LONG_FORM('U'),

    /**
     * The message is sent when an order or a side of a quote is being cancelled. All remaining contracts are no longer accessible so the side should be removed from the book.
     */
    SINGLE_SIDE_DELETE_MESSAGE('D'),

    /**
     * This message is sent whenever an order or a side of a quote is being updated for price and (or) contracts. The reference number associated with the order quote is unchanged.
     */
    SINGLE_SIDE_CHANGE_MESSAGE('G'),

    /**
     * This message is sent whenever a quote on the book is replaced. The replaced quote has new sequence numbers on both sides. These new sequence numbers replace the prior sequence numbers on the quote.
     */
    QUOTE_REPLACE_MESSAGE_SHORT_FORM('k'),

    /**
     * This message is sent whenever a quote on the book is replaced. The replaced quote has new sequence numbers on both sides. These new sequence numbers replace the prior sequence numbers on the quote.
     */
    QUOTE_REPLACE_MESSAGE_LONG_FORM('K'),

    /**
     * The message is sent when a single quote is being cancelled. All remaining contracts are no longer accessible so the quote should be removed from the book.
     */
    QUOTE_DELETE_MESSAGE('Y'),

    /**
     * This Options Trade Message is designed to provide execution details for normal match events involving non-displayable order types. (Note: There is a separate message for NASDAQ Option auction events.)
     */
    OPTIONS_TRADE_MESSAGES_NON_AUCTION('P'),

    /**
     * This message will also be used to report all executions within a price improvement (PRISM) auction.
     */
    OPTIONS_CROSS_TRADE_MESSAGE('Q'),

    /**
     * The Broken Trade Message is sent whenever an execution on NASDAQ is broken. An execution may be broken if it is found to be “clearly erroneous” pursuant to NASDAQ’s Clearly Erroneous Policy. A trade break is final; once a trade is broken, it cannot be reinstated.
     */
    BROKEN_TRADE_ORDER_EXECUTED_MESSAGE('B'),

    /**
     * For the NASDAQ Opening Auction, NASDAQ will begin the dissemination of NOII messages for a put or a call option five minutes prior to the start of opening process event and two minutes prior to the halt resumption (reopening) process event.
     */
    NOII_MESSAGE('I'),

    /**
     * The End of replay Sequence message reflects the sequence number at the time replay of existing messages is complete. The firms can then use this sequence number to resume on the real time Mold channel.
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
