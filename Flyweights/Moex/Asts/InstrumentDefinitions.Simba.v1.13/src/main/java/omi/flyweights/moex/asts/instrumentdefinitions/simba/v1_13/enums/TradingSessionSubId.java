package omi.flyweights.moex.asts.instrumentdefinitions.simba.v1_13.enums;

/**
 * TradingSessionSubID
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingSessionSubId {

    /**
     * Unavailable for trading
     */
    UNAVAILABLE('N'),

    /**
     * Opening period
     */
    OPENING('O'),

    /**
     * The trading session is closed
     */
    CLOSED('C'),

    /**
     * Closing period
     */
    CLOSING('F'),

    /**
     * Trading break
     */
    BREAK('B'),

    /**
     * The trading session
     */
    TRADING('T'),

    /**
     * Opening Auction
     */
    A_OPENING('S'),

    /**
     * Closing Auction
     */
    A_CLOSING('L'),

    /**
     * Auction in large packages
     */
    A_LARGE_PACKAGES('D'),

    /**
     * Discrete auction
     */
    A_DISCRETE('I'),

    /**
     * Auction: Trading at the Closing price
     */
    A_CLOSING_PRICE('E'),

    /**
     * Auction: Bid Collection
     */
    A_BID_COLLECTION('A'),

    /**
     * Auction: Making trades
     */
    A_TRADES('a'),

    /**
     * Auction: Bids are blocked
     */
    A_BIDS_BLOCKED('b'),

    /**
     * Auction: Bids execute
     */
    A_BIDS_EXCECUTE('p');

    private static final TradingSessionSubId[] BY_WIRE = new TradingSessionSubId[256];

    static {
        for (TradingSessionSubId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingSessionSubId(char wire) {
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
    public static TradingSessionSubId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
