package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * Defines the SecurityMassTradingStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityMassTradingStatus {

    /**
     * Trading Halt
     */
    TRADING_HALT((short) 2),

    /**
     * Market Imbalance Buy
     */
    MARKET_IMBALANCE_BUY((short) 7),

    /**
     * Market Imbalance Sell
     */
    MARKET_IMBALANCE_SELL((short) 8),

    /**
     * Closed
     */
    CLOSED((short) 200),

    /**
     * Restricted
     */
    RESTRICTED((short) 201),

    /**
     * Book
     */
    BOOK((short) 202),

    /**
     * Continuous
     */
    CONTINUOUS((short) 203),

    /**
     * Opening Auction
     */
    OPENING_AUCTION((short) 204),

    /**
     * Opening Auction Freeze
     */
    OPENING_AUCTION_FREEZE((short) 205),

    /**
     * Intraday Auction
     */
    INTRADAY_AUCTION((short) 206),

    /**
     * Intraday Auction Freeze
     */
    INTRADAY_AUCTION_FREEZE((short) 207),

    /**
     * Circuit Breaker Auction
     */
    CIRCUIT_BREAKER_AUCTION((short) 208),

    /**
     * Circuit Breaker Auction Freeze
     */
    CIRCUIT_BREAKER_AUCTION_FREEZE((short) 209),

    /**
     * Closing Auction
     */
    CLOSING_AUCTION((short) 210),

    /**
     * Closing Auction Freeze
     */
    CLOSING_AUCTION_FREEZE((short) 211),

    /**
     * Ipo Auction
     */
    IPO_AUCTION((short) 212),

    /**
     * Ipo Auction Freeze
     */
    IPO_AUCTION_FREEZE((short) 213),

    /**
     * Pre Call
     */
    PRE_CALL((short) 214),

    /**
     * Call
     */
    CALL((short) 215),

    /**
     * Freeze
     */
    FREEZE((short) 216),

    /**
     * Trade At Close
     */
    TRADE_AT_CLOSE((short) 217),

    /**
     * Retail Pre Call
     */
    RETAIL_PRE_CALL((short) 218),

    /**
     * Retail Call
     */
    RETAIL_CALL((short) 219),

    /**
     * Circuit Breaker Auction Triggered By Static Limit Breach
     */
    CIRCUIT_BREAKER_AUCTION_TRIGGERED_BY_STATIC_LIMIT_BREACH((short) 220),

    /**
     * Circuit Breaker Auction Triggered By Static Limit Breach Freeze
     */
    CIRCUIT_BREAKER_AUCTION_TRIGGERED_BY_STATIC_LIMIT_BREACH_FREEZE((short) 221),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final SecurityMassTradingStatus[] BY_WIRE = new SecurityMassTradingStatus[256];

    static {
        for (SecurityMassTradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityMassTradingStatus(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SecurityMassTradingStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
