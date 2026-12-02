package omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.enums;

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
     * A Complex Strategy Directory Message containing the strategy definition will be sent whenever a complex order is added in the system.
     */
    COMPLEX_STRATEGY_DIRECTORY_MESSAGE('s'),

    /**
     * The options system uses this administrative message to indicate the current trading status of an index or equity option within the options market.
     */
    STRATEGY_TRADING_ACTION_MESSAGE('H'),

    /**
     * A Complex Add Order Message indicates that a new order has been accepted and was added to the displayable book.
     */
    ADD_ORDER_SHORT_FORM_MESSAGE('r'),

    /**
     * A Complex Add Order Message indicates that a new order has been accepted and was added to the displayable book. Long form.
     */
    ADD_ORDER_LONG_FORM_MESSAGE('o'),

    /**
     * This message is sent whenever a Side order is executed in whole or in part.
     */
    SINGLE_SIDE_EXECUTED_MESSAGE('t'),

    /**
     * This message is sent whenever an incoming Side order is executed against the book in whole or in part at a price different from the initial display price.
     */
    SINGLE_SIDE_EXECUTED_WITH_PRICE_MESSAGE('T'),

    /**
     * This message is sent whenever an order on the book is replaced. The replacement has a new sequence number and replaces the prior sequence number.
     */
    SINGLE_SIDE_REPLACE_SHORT_FORM_MESSAGE('i'),

    /**
     * This message is sent whenever an order on the book is replaced. The replacement has a new sequence number and replaces the prior sequence number. Long form.
     */
    SINGLE_SIDE_REPLACE_LONG_FORM_MESSAGE('I'),

    /**
     * The message is sent when an order is being cancelled. All remaining contracts are no longer accessible so the side should be removed from the book.
     */
    SINGLE_SIDE_DELETE_MESSAGE('D'),

    /**
     * This message is sent whenever an order is being updated for price and (or) contracts. The reference number associated with the order is unchanged.
     */
    SINGLE_SIDE_UPDATE_MESSAGE('P'),

    /**
     * This Options Trade Message is designed to provide execution details for normal match events involving non-display able order types.
     */
    COMPLEX_STRATEGY_TRADE_MESSAGE('q'),

    /**
     * This message is used to announce strategy auctions. The start of auction is announced, followed by possible updates on the auction, and announcing the end of the auction.
     */
    COMPLEX_STRATEGY_AUCTION_MESSAGE('a'),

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
