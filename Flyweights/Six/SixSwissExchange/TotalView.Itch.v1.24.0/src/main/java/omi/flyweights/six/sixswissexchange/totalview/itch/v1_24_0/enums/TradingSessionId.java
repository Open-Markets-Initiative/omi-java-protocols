package omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.enums;

/**
 * Trading Session Id
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingSessionId {

    /**
     * Opening Auction
     */
    OPENING_AUCTION('0'),

    /**
     * Intraday Auction
     */
    INTRADAY_AUCTION('1'),

    /**
     * Continuous Trading
     */
    CONTINUOUS_TRADING('2'),

    /**
     * Closing Auction
     */
    CLOSING_AUCTION('3'),

    /**
     * At Market Close (Trading-At-Last)
     */
    AT_MARKET_CLOSE('4');

    private static final TradingSessionId[] BY_WIRE = new TradingSessionId[256];

    static {
        for (TradingSessionId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingSessionId(char wire) {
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
    public static TradingSessionId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
