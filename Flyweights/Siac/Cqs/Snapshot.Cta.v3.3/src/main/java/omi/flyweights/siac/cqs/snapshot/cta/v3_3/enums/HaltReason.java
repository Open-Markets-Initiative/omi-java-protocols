package omi.flyweights.siac.cqs.snapshot.cta.v3_3.enums;

/**
 * Denotes the reason for the Trading Halt
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HaltReason {

    /**
     * Halt Reason Not Applicable
     */
    HALT_REASON_NOT_APPLICABLE(' '),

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
     * Non-Regulatory
     */
    ORDER_IMBALANCE('I'),

    /**
     * Regulatory
     */
    LIMIT_UP_LIMIT_DOWN_LULD_TRADING_PAUSE('M'),

    /**
     * Non-Regulatory
     */
    CORPORATE_ACTION('N'),

    /**
     * Non-Regulatory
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
     * Non-Regulatory
     */
    OPERATIONAL('X'),

    /**
     * Non-Regulatory
     */
    SUB_PENNY_TRADING('Y'),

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
    MARKET_WIDE_CIRCUIT_BREAKER_LEVEL_3_BREACHED('3');

    private static final HaltReason[] BY_WIRE = new HaltReason[256];

    static {
        for (HaltReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    HaltReason(char wire) {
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
    public static HaltReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
