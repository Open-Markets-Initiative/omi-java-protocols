package omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.enums;

/**
 * Single ASCII character identifying the sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * The Symbol Clear message instructs feed recipients to clear all orders for the Cboe book in the specified symbol. This message will be sent at startup each day.
     */
    SYMBOL_CLEAR_MESSAGE('s'),

    /**
     * An add order message represents a newly accepted visible order on the Cboe book. It includes a day-specific Order ID assigned by Cboe to the order.
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * Only used on the Cboe European platform. As Add Order Message above, but with longer fields for Shares, Price and Symbol.
     */
    ADD_ORDER_MESSAGE_LONG_FORM('c'),

    /**
     * The Expanded Add Order is used on the Cboe Europe TRF platform to provide visibility of Systematic Internalizer quotes. (SI Quotes are not executable via the TRF platform.)
     */
    ADD_ORDER_EXPANDED('t'),

    /**
     * Order Executed Message
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * Only used on the Cboe European platform. As Order Executed Message above, but with a longer field for Executed Shares.
     */
    ORDER_EXECUTED_MESSAGE_LONG_FORM('e'),

    /**
     * Order Cancel Messages are sent when a visible order on the Cboe book is cancelled in whole or in part.
     */
    ORDER_CANCEL_MESSAGE('X'),

    /**
     * Only used on the Cboe European platform. As Order Cancel Message above, but with a longer field for Cancelled Shares.
     */
    ORDER_CANCEL_MESSAGE_LONG_FORM('x'),

    /**
     * Trade Message
     */
    TRADE_MESSAGE('P'),

    /**
     * Only used on the Cboe European platform. As Trade Message above, but with longer fields for Shares and Price.
     */
    TRADE_MESSAGE_LONG_FORM('q'),

    /**
     * Only used on the Cboe European platform. This provides extended details of trades reported to or executed by Cboe.
     */
    TRADE_MESSAGE_EXTENDED_FORM('O'),

    /**
     * Only used on the Cboe European Trade Reporting Facility. This provides details of trades reported to Cboe, but traded on a symbol not currently known to Cboe.
     */
    TRADE_MESSAGE_UNKNOWN_SYMBOL('k'),

    /**
     * The Trading Status Message is used to indicate the current trading status of a security. A Trading Status Message will be sent whenever a security's trading status changes.
     */
    TRADING_STATUS_MESSAGE('H'),

    /**
     * Only used on the Cboe European platform. The Statistics Message is used to disseminate the statistics prices: opening, closing, high, low.
     */
    STATISTICS_MESSAGE('Z'),

    /**
     * Auction Update messages are used to disseminate indicative price and size information during auctions for Cboe auction eligible securities. For Opening and Closing auctions, Auction Update messages are published periodically during the call and extension phases of the auction process.
     */
    AUCTION_UPDATE_MESSAGE('l'),

    /**
     * Auction Summary messages are used to disseminate the results of an auction in a Cboe auction eligible security.
     */
    AUCTION_SUMMARY_MESSAGE('j');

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
