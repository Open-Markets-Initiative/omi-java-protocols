package omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.enums;

import java.util.Optional;

/**
 * Sequenced Message Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * The Symbol Clear message instructs feed recipients to clear all orders for the Cboe book in the specified symbol.
     */
    SYMBOL_CLEAR_MESSAGE('s', "The Symbol Clear message instructs feed recipients to clear all orders for the Cboe book in the specified symbol."),

    /**
     * An Add Order message represents a newly accepted visible order on the Cboe book.
     */
    ADD_ORDER_SHORT_MESSAGE('A', "An Add Order message represents a newly accepted visible order on the Cboe book."),

    /**
     * The long version of the Add Order message accommodates larger symbol sizes possible through the ISRA plan.
     */
    ADD_ORDER_LONG_MESSAGE('d', "The long version of the Add Order message accommodates larger symbol sizes possible through the ISRA plan."),

    /**
     * The extended version of the Add Order message accommodates larger prices.
     */
    ADD_ORDER_EXTENDED_MESSAGE('1', "The extended version of the Add Order message accommodates larger prices."),

    /**
     * Order Executed messages are sent when a visible order on the Cboe book is executed in whole or in part.
     */
    ORDER_EXECUTED_MESSAGE('E', "Order Executed messages are sent when a visible order on the Cboe book is executed in whole or in part."),

    /**
     * Order Cancel messages are sent when a visible order on the Cboe book is canceled in whole or in part.
     */
    ORDER_CANCEL_MESSAGE('X', "Order Cancel messages are sent when a visible order on the Cboe book is canceled in whole or in part."),

    /**
     * The Time Reference message is used to provide a midnight reference point for recipients of the feed. It is sent whenever the system starts up and when the system crosses a midnight boundary. All subsequent Timestamp values will use the last Midnight Reference until another Time Reference message is received. The Timestamp field will contain the offset from the Trade Date of the Time Reference message.
     */
    TIME_REFERENCE_MESSAGE('T', "The Time Reference message is used to provide a midnight reference point for recipients of the feed. It is sent whenever the system starts up and when the system crosses a midnight boundary. All subsequent Timestamp values will use the last Midnight Reference until another Time Reference message is received. The Timestamp field will contain the offset from the Trade Date of the Time Reference message."),

    /**
     * The Trade message provides information about executions of non-displayed orders or shares on the Cboe book and routed orders.
     */
    TRADE_SHORT_MESSAGE('P', "The Trade message provides information about executions of non-displayed orders or shares on the Cboe book and routed orders."),

    /**
     * The long version of the Trade message accommodates larger symbol sizes possible through the ISRA plan.
     */
    TRADE_LONG_MESSAGE('r', "The long version of the Trade message accommodates larger symbol sizes possible through the ISRA plan."),

    /**
     * The extended version of the Trade message accommodates larger prices.
     */
    TRADE_EXTENDED_MESSAGE('2', "The extended version of the Trade message accommodates larger prices."),

    /**
     * The Trade Break message is sent whenever an execution on Cboe is broken.
     */
    TRADE_BREAK_MESSAGE('B', "The Trade Break message is sent whenever an execution on Cboe is broken."),

    /**
     * The Trading Status message is used to indicate the current trading status of a security.
     */
    TRADING_STATUS_MESSAGE('H', "The Trading Status message is used to indicate the current trading status of a security."),

    /**
     * Auction Update messages are used to disseminate Cboe price and size information during auctions for Cboe listed securities on BZX, and for Periodic Auctions on BYX.
     */
    AUCTION_UPDATE_MESSAGE('I', "Auction Update messages are used to disseminate Cboe price and size information during auctions for Cboe listed securities on BZX, and for Periodic Auctions on BYX."),

    /**
     * The extended version of the BZX Auction Update message accommodates larger prices.
     */
    EXTENDED_AUCTION_UPDATE_MESSAGE('3', "The extended version of the BZX Auction Update message accommodates larger prices."),

    /**
     * Auction Summary messages are used to disseminate the results of an auction of a Cboe listed security on BZX, and for Periodic Auctions on BYX.
     */
    AUCTION_SUMMARY_MESSAGE('J', "Auction Summary messages are used to disseminate the results of an auction of a Cboe listed security on BZX, and for Periodic Auctions on BYX."),

    /**
     * The extended version of the Auction Summary message accommodates larger prices.
     */
    EXTENDED_AUCTION_SUMMARY_MESSAGE('4', "The extended version of the Auction Summary message accommodates larger prices."),

    /**
     * The Retail Price Improvement message is only available on the BYX and EDGX Exchanges. This message is a Retail Liquidity Indicator (RLI) that includes symbol and side, but not price and size.
     */
    RETAIL_PRICE_IMPROVEMENT_MESSAGE('R', "The Retail Price Improvement message is only available on the BYX and EDGX Exchanges. This message is a Retail Liquidity Indicator (RLI) that includes symbol and side, but not price and size.");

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
            case 'A' -> Optional.of(ADD_ORDER_SHORT_MESSAGE);
            case 'd' -> Optional.of(ADD_ORDER_LONG_MESSAGE);
            case '1' -> Optional.of(ADD_ORDER_EXTENDED_MESSAGE);
            case 'E' -> Optional.of(ORDER_EXECUTED_MESSAGE);
            case 'X' -> Optional.of(ORDER_CANCEL_MESSAGE);
            case 'T' -> Optional.of(TIME_REFERENCE_MESSAGE);
            case 'P' -> Optional.of(TRADE_SHORT_MESSAGE);
            case 'r' -> Optional.of(TRADE_LONG_MESSAGE);
            case '2' -> Optional.of(TRADE_EXTENDED_MESSAGE);
            case 'B' -> Optional.of(TRADE_BREAK_MESSAGE);
            case 'H' -> Optional.of(TRADING_STATUS_MESSAGE);
            case 'I' -> Optional.of(AUCTION_UPDATE_MESSAGE);
            case '3' -> Optional.of(EXTENDED_AUCTION_UPDATE_MESSAGE);
            case 'J' -> Optional.of(AUCTION_SUMMARY_MESSAGE);
            case '4' -> Optional.of(EXTENDED_AUCTION_SUMMARY_MESSAGE);
            case 'R' -> Optional.of(RETAIL_PRICE_IMPROVEMENT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
