package omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.enums;

/**
 * Trading action reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingActionReason {

    /**
     * Normal Trading
     */
    NORMAL_TRADING('N'),

    /**
     * Volatility Auction
     */
    VOLATILITY_AUCTION('H'),

    /**
     * Continuous Auction Start
     */
    CONTINUOUS_AUCTION_START('A'),

    /**
     * Continuous Auction End
     */
    CONTINUOUS_AUCTION_END('B'),

    /**
     * News Pending
     */
    NEWS_PENDING('Q'),

    /**
     * Static Price Band Breach
     */
    STATIC_PRICE_BAND_BREACH('S'),

    /**
     * Market Surveillance Suspension
     */
    MARKET_SURVEILLANCE_SUSPENSION('M'),

    /**
     * Suspension By Market Of Origin
     */
    SUSPENSION_BY_MARKET_OF_ORIGIN('O'),

    /**
     * Non Compliance
     */
    NON_COMPLIANCE('C'),

    /**
     * Start Of Indication Of Interest
     */
    START_OF_INDICATION_OF_INTEREST('I'),

    /**
     * Expired Security Is Unavailable For Trading
     */
    EXPIRED_SECURITY_IS_UNAVAILABLE_FOR_TRADING('E'),

    /**
     * Not Yet Available For Trading
     */
    NOT_YET_AVAILABLE_FOR_TRADING('L');

    private static final TradingActionReason[] BY_WIRE = new TradingActionReason[256];

    static {
        for (TradingActionReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingActionReason(char wire) {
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
    public static TradingActionReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
