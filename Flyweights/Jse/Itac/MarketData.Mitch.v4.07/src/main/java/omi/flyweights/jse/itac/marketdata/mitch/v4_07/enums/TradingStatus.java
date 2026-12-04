package omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums;

/**
 * Indicated only when the message is sent as a book level complete and the Snapshot Type is Order Book or Statistics.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Halt
     */
    HALT('H'),

    /**
     * Regular Trading Or Start Trade Reporting
     */
    REGULAR_TRADING_OR_START_TRADE_REPORTING('T'),

    /**
     * Opening Auction Call
     */
    OPENING_AUCTION_CALL('a'),

    /**
     * Post Close
     */
    POST_CLOSE('b'),

    /**
     * Market Close
     */
    MARKET_CLOSE('c'),

    /**
     * Closing Auction Call
     */
    CLOSING_AUCTION_CALL('d'),

    /**
     * Volatility Auction Call
     */
    VOLATILITY_AUCTION_CALL('e'),

    /**
     * End Of Day Volume Auction Call
     */
    END_OF_DAY_VOLUME_AUCTION_CALL('E'),

    /**
     * Re Opening Auction Call
     */
    RE_OPENING_AUCTION_CALL('f'),

    /**
     * Pause
     */
    PAUSE('l'),

    /**
     * Futures Close Out
     */
    FUTURES_CLOSE_OUT('p'),

    /**
     * Closing Price Cross
     */
    CLOSING_PRICE_CROSS('s'),

    /**
     * Intra Day Auction Call
     */
    INTRA_DAY_AUCTION_CALL('u'),

    /**
     * End Trade Reporting
     */
    END_TRADE_REPORTING('v'),

    /**
     * No Active Session
     */
    NO_ACTIVE_SESSION('w'),

    /**
     * End Of Post Close
     */
    END_OF_POST_CLOSE('x'),

    /**
     * Start Of Trading
     */
    START_OF_TRADING('y'),

    /**
     * Closing Price Publication
     */
    CLOSING_PRICE_PUBLICATION('z'),

    /**
     * Fx Auction Call
     */
    FX_AUCTION_CALL('Z');

    private static final TradingStatus[] BY_WIRE = new TradingStatus[256];

    static {
        for (TradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingStatus(char wire) {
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
    public static TradingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
