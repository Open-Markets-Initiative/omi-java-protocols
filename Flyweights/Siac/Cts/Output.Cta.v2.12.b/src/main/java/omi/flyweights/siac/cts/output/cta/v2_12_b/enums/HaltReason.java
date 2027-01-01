package omi.flyweights.siac.cts.output.cta.v2_12_b.enums;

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
     * Sip Outage Material Sip Latency Or Extraordinary Market Activity
     */
    SIP_OUTAGE_MATERIAL_SIP_LATENCY_OR_EXTRAORDINARY_MARKET_ACTIVITY('A'),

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
     * Etf Intraday Indicative Value Etf Component Prices Not Available
     */
    ETF_INTRADAY_INDICATIVE_VALUE_ETF_COMPONENT_PRICES_NOT_AVAILABLE('F'),

    /**
     * Order Imbalance
     */
    ORDER_IMBALANCE('I'),

    /**
     * Limit Up Limit Down Luld Trading Pause
     */
    LIMIT_UP_LIMIT_DOWN_LULD_TRADING_PAUSE('M'),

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
     * Primary Listing Exchange Discretionary Halt
     */
    PRIMARY_LISTING_EXCHANGE_DISCRETIONARY_HALT('V'),

    /**
     * Operational
     */
    OPERATIONAL('X'),

    /**
     * Sub Penny Trading
     */
    SUB_PENNY_TRADING('Y'),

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
