package omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v2_2.enums;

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
    DERIVATIVE_DIRECTORY_MESSAGE('R'),

    /**
     * The options system uses this administrative message to indicate the current trading status of an option.
     */
    TRADING_ACTION_MESSAGE('H'),

    /**
     * An Add Order Short Form Message indicates a new order or new quote accepted by the system.
     */
    ADD_ORDER_SHORT_FORM_MESSAGE('a'),

    /**
     * An Add Order Long Form Message indicates a new order or new quote accepted by the system.
     */
    ADD_ORDER_LONG_FORM_MESSAGE('A'),

    /**
     * An Add Quote Short Form Message indicates a new two-sided quote accepted by the system.
     */
    ADD_QUOTE_SHORT_FORM_MESSAGE('j'),

    /**
     * An Add Quote Long Form Message indicates a new two-sided quote accepted by the system.
     */
    ADD_QUOTE_LONG_FORM_MESSAGE('J'),

    /**
     * This message is sent whenever an order on the book is executed in whole or in part.
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * This message is sent whenever an order on the book is executed in whole or in part at a price different from the initial display price.
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * This message is sent whenever an order on the book is modified as a result of a partial cancellation.
     */
    ORDER_CANCEL_MESSAGE('X'),

    /**
     * This message is sent whenever an order on the book is replaced.
     */
    ORDER_REPLACE_SHORT_FORM_MESSAGE('u'),

    /**
     * This message is sent whenever an order on the book is replaced.
     */
    ORDER_REPLACE_LONG_FORM_MESSAGE('U'),

    /**
     * This message is sent whenever an order on the book is being deleted.
     */
    ORDER_DELETE_MESSAGE('D'),

    /**
     * This message is sent whenever an order is being updated for price and (or) contracts.
     */
    ORDER_CHANGE_MESSAGE('G'),

    /**
     * This message is sent whenever a quote on the book is replaced.
     */
    QUOTE_REPLACE_SHORT_FORM_MESSAGE('k'),

    /**
     * This message is sent whenever a quote on the book is replaced.
     */
    QUOTE_REPLACE_LONG_FORM_MESSAGE('K'),

    /**
     * This message is sent whenever a quote on the book is being deleted.
     */
    QUOTE_DELETE_MESSAGE('Y'),

    /**
     * The Trade Message is designed to provide execution details for the normal different types of trades.
     */
    TRADE_MESSAGE('Q'),

    /**
     * This message is used to announce opening and re-opening auctions.
     */
    NET_ORDER_IMBALANCE_MESSAGE('I'),

    /**
     * The End of Replay Sequence message reflects the sequence number at the time replay of existing messages is complete.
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
