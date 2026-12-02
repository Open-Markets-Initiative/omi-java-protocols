package omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.enums;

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
     * Derivative Directory Message for active options symbols.
     */
    DERIVATIVE_DIRECTORY_MESSAGE('m'),

    /**
     * The options system uses this administrative message to indicate the current trading status of an index or equity option within the options market.
     */
    TRADING_ACTION_MESSAGE('H'),

    /**
     * An Add Order Message indicates that a new order has been accepted and was added to the displayable book.
     */
    ADD_ORDER_SHORT_FORM_MESSAGE('r'),

    /**
     * An Add Order Message indicates that a new order has been accepted and was added to the displayable book.
     */
    ADD_ORDER_LONG_FORM_MESSAGE('o'),

    /**
     * An Add Quote Message indicates that a new quote has been accepted and was added to the displayable book.
     */
    ADD_QUOTE_SHORT_FORM_MESSAGE('j'),

    /**
     * An Add Quote Message indicates that a new quote has been accepted and was added to the displayable book.
     */
    ADD_QUOTE_LONG_FORM_MESSAGE('J'),

    /**
     * This message is sent whenever a Side order is executed in whole or in part.
     */
    SINGLE_SIDE_EXECUTED_MESSAGE('e'),

    /**
     * This message is sent whenever an incoming Side order is executed against the book in whole or in part at a price different from the initial display price.
     */
    SINGLE_SIDE_EXECUTED_WITH_PRICE_MESSAGE('c'),

    /**
     * This message is sent whenever an order on the book is modified as a result of a partial cancellation.
     */
    ORDER_CANCEL_MESSAGE('X'),

    /**
     * This message is sent whenever an order or one side of a quote on the book is replaced.
     */
    SINGLE_SIDE_REPLACE_SHORT_FORM_MESSAGE('u'),

    /**
     * This message is sent whenever an order or one side of a quote on the book is replaced.
     */
    SINGLE_SIDE_REPLACE_LONG_FORM_MESSAGE('U'),

    /**
     * The message is sent when an order or a side of a quote is being cancelled. All remaining contracts are no longer accessible so the side should be removed from the book.
     */
    SINGLE_SIDE_DELETE_MESSAGE('D'),

    /**
     * This message is sent whenever an order or a side of a quote is being updated for price and (or) contracts.
     */
    SINGLE_SIDE_UPDATE_MESSAGE('G'),

    /**
     * This message is sent whenever a quote on the book is replaced.
     */
    QUOTE_REPLACE_SHORT_FORM_MESSAGE('k'),

    /**
     * This message is sent whenever a quote on the book is replaced.
     */
    QUOTE_REPLACE_LONG_FORM_MESSAGE('K'),

    /**
     * The message is sent when a single quote is being cancelled.
     */
    QUOTE_DELETE_MESSAGE('Y'),

    /**
     * This Options Trade Message is designed to provide execution details for normal match events involving non-displayable order types.
     */
    TRADE_MESSAGE('q'),

    /**
     * This message is used to announce opening and re-opening auctions only.
     */
    NET_ORDER_IMBALANCE_MESSAGE('O'),

    /**
     * The End of replay Sequence message reflects the sequence number at the time replay of existing messages is complete.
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
