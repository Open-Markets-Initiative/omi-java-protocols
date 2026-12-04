package omi.flyweights.nasdaq.nordicequities.totalview.glimpse.v3_00_1.enums;

/**
 * Trading state of the order book
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SymbolState {

    /**
     * Closed
     */
    CLOSED('C'),

    /**
     * Pre Open
     */
    PRE_OPEN('P'),

    /**
     * Opening Auction
     */
    OPENING_AUCTION('O'),

    /**
     * Continuous Trading
     */
    CONTINUOUS_TRADING('T'),

    /**
     * Scheduled Intraday Auction
     */
    SCHEDULED_INTRADAY_AUCTION('I'),

    /**
     * Closing Auction
     */
    CLOSING_AUCTION('L'),

    /**
     * Post Trade
     */
    POST_TRADE('S'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Auction Period
     */
    AUCTION_PERIOD('Q'),

    /**
     * Trading At Closing Price
     */
    TRADING_AT_CLOSING_PRICE('A');

    private static final SymbolState[] BY_WIRE = new SymbolState[256];

    static {
        for (SymbolState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SymbolState(char wire) {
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
    public static SymbolState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
