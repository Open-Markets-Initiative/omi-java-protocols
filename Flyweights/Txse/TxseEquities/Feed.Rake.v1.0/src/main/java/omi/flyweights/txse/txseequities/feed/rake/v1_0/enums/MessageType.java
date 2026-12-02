package omi.flyweights.txse.txseequities.feed.rake.v1_0.enums;

/**
 * Higher-level protocol message type code identifying the payload that follows. Interpretation is protocol-specific.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Market-wide status representing the overall state of the trading session.
     */
    TRADING_SESSION_STATUS_MESSAGE((byte) 105),

    /**
     * Symbol definition containing instrument details and trading parameters for a security. A DefineSymbol will be followed by a SymbolStatus message establishing the initial trading state for the symbol. Clients must treat a symbol as operationally HALTED while awaiting the accompanying SymbolStatus.
     */
    DEFINE_SYMBOL_MESSAGE((byte) 115),

    /**
     * Symbol-specific trading status representing the current state and restrictions for an individual security. A SymbolStatus is sent for every symbol, including those that open in the TRADING state. Clients must treat a symbol as operationally HALTED while awaiting the first SymbolStatus. Subsequent SymbolStatus messages are sent whenever the trading state or short-sale restriction changes.
     */
    SYMBOL_STATUS_MESSAGE((byte) 121),

    /**
     * Details for a newly added order for display to the TXSE book.
     */
    ADD_ORDER_MESSAGE((byte) 97),

    /**
     * Details for an order deleted in its entirety from the TXSE book.
     */
    DELETE_ORDER_MESSAGE((byte) 100),

    /**
     * Indicates that an order displayed on the TXSE book has executed in part or in full at its previously displayed price.
     */
    EXECUTE_ORDER_MESSAGE((byte) 101),

    /**
     * Indicates that an order displayed on the TXSE book has executed in part or in full at this specified price.
     */
    EXECUTE_ORDER_WITH_PRICE_MESSAGE((byte) 112),

    /**
     * Modify an order by reducing its size without losing priority on the TXSE book.
     */
    MODIFY_SIZE_DOWN_MESSAGE((byte) 109),

    /**
     * Replace an order, possibly changing price level and size (which can increase), losing priority on the TXSE book.
     */
    REPLACE_ORDER_MESSAGE((byte) 114),

    /**
     * Execution of non-displayed liquidity.
     */
    TRADE_MESSAGE((byte) 116),

    /**
     * Break a previous trade or execution by execution identifier.
     */
    BREAK_TRADE_MESSAGE((byte) 98),

    /**
     * Published every 5 seconds during the Accumulation Period to indicate projected auction size. Reports the matched volume and excess side that would result if the auction crossed at that moment, considering only Auction-Only orders; the Continuous Book is excluded. Emitted for OPENING and CLOSING auction types only. Not emitted for HALT or IPO auctions, which proceed directly to the Band Window phase at onset (see AuctionBandWindow).
     */
    AUCTION_PREAMBLE_MESSAGE((byte) 117),

    /**
     * Published every 5 seconds during the Band Window to report Auction-Only volume positioned at each Participation Band boundary. The Participation Band is a volatility-based price range; its derivation methodology is described in the Participation Bands specification. Auction-Only orders entered during the Band Window that are priced outside the band have their price adjusted to the nearest boundary. The Continuous Book is excluded. Volume counting at boundaries: a limit order is counted at each boundary price at which it would be eligible to execute; a market order is counted at both boundaries. Example: a limit buy at $10.05 counts at the lower boundary if lower = $10.05, but not at the upper boundary if upper = $10.10.
     */
    AUCTION_BAND_WINDOW_MESSAGE((byte) 118),

    /**
     * Summary of an auction cross. Emitted before any per-order auction execution messages for the same cross. Universal lifecycle terminator — emitted for every auction. Encoding: (a) matchedShares &gt; 0 with a valid auctionPrice indicates a normal cross; (b) matchedShares = 0 with a valid auctionPrice indicates a zero-share completion (e.g., halt-into-close default or demand failure); (c) matchedShares = 0 with auctionPrice = CANCELED_SENTINEL indicates a canceled auction. Where the feed publishes per-order auction executions, those executions share this message's execId.
     */
    AUCTION_PRINT_MESSAGE((byte) 110);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MessageType(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
