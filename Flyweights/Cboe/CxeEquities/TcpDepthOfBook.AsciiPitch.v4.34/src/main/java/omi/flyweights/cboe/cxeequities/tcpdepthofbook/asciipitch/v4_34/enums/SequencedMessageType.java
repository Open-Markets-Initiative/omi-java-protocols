package omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_34.enums;

/**
 * Single ASCII character identifying the sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Instructs feed recipients to clear all orders for the Cboe book in the specified symbol; sent in recovery events such as a data centre fail-over.
     */
    SYMBOL_CLEAR_MESSAGE('h'),

    /**
     * Represents a newly accepted visible order on the Cboe book with a day-specific Order ID.
     */
    ADD_ORDER_MESSAGE('K'),

    /**
     * Cboe European platform only. As Add Order Message but with longer Shares, Symbol and Price fields.
     */
    ADD_ORDER_MESSAGE_LONG_FORM('M'),

    /**
     * Sent when a visible order on the Cboe book is executed in whole or in part at the original Add Order price.
     */
    ORDER_EXECUTED_MESSAGE('N'),

    /**
     * Cboe European platform only. As Order Executed Message but with a longer Executed Shares field.
     */
    ORDER_EXECUTED_MESSAGE_LONG_FORM('g'),

    /**
     * Sent when a visible order on the Cboe book is cancelled in whole or in part.
     */
    ORDER_CANCEL_MESSAGE('F'),

    /**
     * Cboe European platform only. As Order Cancel Message but with a longer Cancelled Shares field.
     */
    ORDER_CANCEL_MESSAGE_LONG_FORM('G'),

    /**
     * Provides information about executions of non-displayed orders/shares and negotiated trades. Does not alter the book.
     */
    TRADE_MESSAGE('V'),

    /**
     * Cboe European platform only. As Trade Message but with longer Shares and Price fields.
     */
    TRADE_MESSAGE_LONG_FORM('W'),

    /**
     * Cboe European platform only. Extended details of trades reported to or executed by Cboe (e.g. privately negotiated trades brought on-exchange).
     */
    TRADE_MESSAGE_EXTENDED_FORM('v'),

    /**
     * Cboe European Trade Reporting Facility only. Trades reported to Cboe on a symbol not currently known, identified by ISIN and currency.
     */
    TRADE_MESSAGE_UNKNOWN_SYMBOL('w'),

    /**
     * Indicates the current trading status of a security; sent whenever the status changes and for all Suspended securities before trading hours.
     */
    TRADING_STATUS_MESSAGE('a'),

    /**
     * Cboe European platform only. Disseminates statistics prices: opening, closing, high, low, previous close.
     */
    STATISTICS_MESSAGE('Y'),

    /**
     * Disseminates indicative price and size information during auctions for Cboe auction-eligible securities.
     */
    AUCTION_UPDATE_MESSAGE('b'),

    /**
     * Disseminates the results of an auction in a Cboe auction-eligible security.
     */
    AUCTION_SUMMARY_MESSAGE('f');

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
