package omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.enums;

/**
 * Sequenced Message Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * The Symbol Clear message instructs feed recipients to clear all orders for the Cboe book in the specified symbol.
     */
    SYMBOL_CLEAR_MESSAGE('s'),

    /**
     * An Add Order message represents a newly accepted visible order on the Cboe book.
     */
    ADD_ORDER_SHORT_MESSAGE('A'),

    /**
     * The long version of the Add Order message accommodates larger symbol sizes possible through the ISRA plan.
     */
    ADD_ORDER_LONG_MESSAGE('d'),

    /**
     * The extended version of the Add Order message accommodates larger prices.
     */
    ADD_ORDER_EXTENDED_MESSAGE('1'),

    /**
     * Order Executed messages are sent when a visible order on the Cboe book is executed in whole or in part.
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * Order Cancel messages are sent when a visible order on the Cboe book is canceled in whole or in part.
     */
    ORDER_CANCEL_MESSAGE('X'),

    /**
     * The Time Reference message is used to provide a midnight reference point for recipients of the feed. It is sent whenever the system starts up and when the system crosses a midnight boundary. All subsequent Timestamp values will use the last Midnight Reference until another Time Reference message is received. The Timestamp field will contain the offset from the Trade Date of the Time Reference message.
     */
    TIME_REFERENCE_MESSAGE('T'),

    /**
     * The Trade message provides information about executions of non-displayed orders or shares on the Cboe book and routed orders.
     */
    TRADE_SHORT_MESSAGE('P'),

    /**
     * The long version of the Trade message accommodates larger symbol sizes possible through the ISRA plan.
     */
    TRADE_LONG_MESSAGE('r'),

    /**
     * The extended version of the Trade message accommodates larger prices.
     */
    TRADE_EXTENDED_MESSAGE('2'),

    /**
     * The Trade Break message is sent whenever an execution on Cboe is broken.
     */
    TRADE_BREAK_MESSAGE('B'),

    /**
     * The Trading Status message is used to indicate the current trading status of a security.
     */
    TRADING_STATUS_MESSAGE('H'),

    /**
     * Auction Update messages are used to disseminate Cboe price and size information during auctions for Cboe listed securities on BZX, and for Periodic Auctions on BYX.
     */
    AUCTION_UPDATE_MESSAGE('I'),

    /**
     * The extended version of the BZX Auction Update message accommodates larger prices.
     */
    EXTENDED_AUCTION_UPDATE_MESSAGE('3'),

    /**
     * Auction Summary messages are used to disseminate the results of an auction of a Cboe listed security on BZX, and for Periodic Auctions on BYX.
     */
    AUCTION_SUMMARY_MESSAGE('J'),

    /**
     * The extended version of the Auction Summary message accommodates larger prices.
     */
    EXTENDED_AUCTION_SUMMARY_MESSAGE('4'),

    /**
     * The Retail Price Improvement message is only available on the BYX and EDGX Exchanges. This message is a Retail Liquidity Indicator (RLI) that includes symbol and side, but not price and size.
     */
    RETAIL_PRICE_IMPROVEMENT_MESSAGE('R');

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
