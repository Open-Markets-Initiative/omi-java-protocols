package omi.flyweights.siac.cqs.output.cta.v2_9.enums;

/**
 * The Security Status Indicator field is used to report trading suspensions in a security, price indications, trading range indications, LULD Price Bands and Market Wide Circuit Breaker activity
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityStatusIndicator {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * Additional Information Requested
     */
    ADDITIONAL_INFORMATION_REQUESTED('A'),

    /**
     * Regulatory Concern
     */
    REGULATORY_CONCERN('C'),

    /**
     * News Released
     */
    NEWS_RELEASED('D'),

    /**
     * Merger Effective
     */
    MERGER_EFFECTIVE('E'),

    /**
     * Etf Component Prices Not Available
     */
    ETF_COMPONENT_PRICES_NOT_AVAILABLE('F'),

    /**
     * Trading Range Indication
     */
    TRADING_RANGE_INDICATION('G'),

    /**
     * Order Imbalance
     */
    ORDER_IMBALANCE('I'),

    /**
     * Luld Trading Pause
     */
    LULD_TRADING_PAUSE('M'),

    /**
     * Corporate Action
     */
    CORPORATE_ACTION('N'),

    /**
     * New Security Offering
     */
    NEW_SECURITY_OFFERING('O'),

    /**
     * News Pending
     */
    NEWS_PENDING('P'),

    /**
     * Intraday Indicative Value Not Available
     */
    INTRADAY_INDICATIVE_VALUE_NOT_AVAILABLE('V'),

    /**
     * Resume
     */
    RESUME('T'),

    /**
     * Operational
     */
    OPERATIONAL('X'),

    /**
     * Sup Penny Trading
     */
    SUP_PENNY_TRADING('Y'),

    /**
     * No Open No Resume
     */
    NO_OPEN_NO_RESUME('Z'),

    /**
     * Luld Price Band
     */
    LULD_PRICE_BAND('0'),

    /**
     * Market Wide Circuit Breaker Level 1 Breached
     */
    MARKET_WIDE_CIRCUIT_BREAKER_LEVEL_1_BREACHED('1'),

    /**
     * Market Wide Circuit Breaker Level 2 Breached
     */
    MARKET_WIDE_CIRCUIT_BREAKER_LEVEL_2_BREACHED('2'),

    /**
     * Market Wide Circuit Breaker Level 3 Breached
     */
    MARKET_WIDE_CIRCUIT_BREAKER_LEVEL_3_BREACHED('3'),

    /**
     * Republished Luld Price Band
     */
    REPUBLISHED_LULD_PRICE_BAND('9');

    private static final SecurityStatusIndicator[] BY_WIRE = new SecurityStatusIndicator[256];

    static {
        for (SecurityStatusIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityStatusIndicator(char wire) {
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
    public static SecurityStatusIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
