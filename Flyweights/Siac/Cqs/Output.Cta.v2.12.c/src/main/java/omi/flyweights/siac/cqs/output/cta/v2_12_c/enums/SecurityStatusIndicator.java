package omi.flyweights.siac.cqs.output.cta.v2_12_c.enums;

/**
 * Reports trading suspensions, price indications, trading range indications, LULD Price Bands and Market Wide Circuit Breaker activity
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityStatusIndicator {

    /**
     * Security Status Indicator Not Applicable
     */
    SECURITY_STATUS_INDICATOR_NOT_APPLICABLE(' '),

    /**
     * Regulatory
     */
    SIP_OUTAGE_MATERIAL_SIP_LATENCY_OR_EXTRAORDINARY_MARKET_ACTIVITY('A'),

    /**
     * Regulatory
     */
    REGULATORY_CONCERN('C'),

    /**
     * Regulatory
     */
    NEWS_RELEASED('D'),

    /**
     * Regulatory
     */
    MERGER_EFFECTIVE('E'),

    /**
     * Regulatory
     */
    ETF_INTRADAY_INDICATIVE_VALUE_ETF_COMPONENT_PRICES_NOT_AVAILABLE('F'),

    /**
     * Non Regulatory
     */
    TRADING_RANGE_INDICATION('G'),

    /**
     * Regulatory
     */
    ORDER_IMBALANCE('I'),

    /**
     * Regulatory
     */
    LIMIT_UP_LIMIT_DOWN_TRADING_PAUSE('M'),

    /**
     * Regulatory
     */
    CORPORATE_ACTION('N'),

    /**
     * Regulatory
     */
    NEW_SECURITY_OFFERING('O'),

    /**
     * Regulatory
     */
    NEWS_PENDING('P'),

    /**
     * Regulatory
     */
    PRIMARY_LISTING_EXCHANGE_DISCRETIONARY_HALT('V'),

    /**
     * Trading no longer suspended
     */
    RESUME('T'),

    /**
     * Regulatory
     */
    OPERATIONAL('X'),

    /**
     * Regulatory
     */
    SUP_PENNY_TRADING('Y'),

    /**
     * Currently not in use
     */
    RESERVED('Z'),

    /**
     * Non Regulatory
     */
    LIMIT_UP_LIMIT_DOWN_PRICE_BAND('0'),

    /**
     * Regulatory
     */
    MARKET_WIDE_CIRCUIT_BREAKER_LEVEL_1_BREACHED('1'),

    /**
     * Regulatory
     */
    MARKET_WIDE_CIRCUIT_BREAKER_LEVEL_2_BREACHED('2'),

    /**
     * Regulatory
     */
    MARKET_WIDE_CIRCUIT_BREAKER_LEVEL_3_BREACHED('3'),

    /**
     * Non Regulatory
     */
    REPUBLISHED_LIMIT_UP_LIMIT_DOWN_PRICE_BAND('9');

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
