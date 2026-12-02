package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_h.enums;

/**
 * The halt or other condition associated with the security status change.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HaltCondition {

    /**
     * Security Not Delayedhalted
     */
    SECURITY_NOT_DELAYEDHALTED('~'),

    /**
     * News Released News Dissemination
     */
    NEWS_RELEASED_NEWS_DISSEMINATION('D'),

    /**
     * Order Imbalance
     */
    ORDER_IMBALANCE('I'),

    /**
     * News Pending
     */
    NEWS_PENDING('P'),

    /**
     * Luld Pause
     */
    LULD_PAUSE('M'),

    /**
     * Equipment Changeover
     */
    EQUIPMENT_CHANGEOVER('X'),

    /**
     * Sip Outage Material Sip Latency Or Extraordinary Market Activity
     */
    SIP_OUTAGE_MATERIAL_SIP_LATENCY_OR_EXTRAORDINARY_MARKET_ACTIVITY('A'),

    /**
     * Regulatory Concern
     */
    REGULATORY_CONCERN('C'),

    /**
     * Merger Effective
     */
    MERGER_EFFECTIVE('E'),

    /**
     * ETF IIV / ETF Components Prices Not Available
     */
    ETF_IIV_ETF_COMPONENTS_PRICES_NOT_AVAILABLE('F'),

    /**
     * Corporate Action
     */
    CORPORATE_ACTION('N'),

    /**
     * New Security Offering
     */
    NEW_SECURITY_OFFERING('O'),

    /**
     * Primary Listing Exchange Discretionary Halt
     */
    PRIMARY_LISTING_EXCHANGE_DISCRETIONARY_HALT('V'),

    /**
     * Suspend Operational Halt
     */
    SUSPEND_OPERATIONAL_HALT('6'),

    /**
     * Market Wide Circuit Breaker Halt Level 1
     */
    MARKET_WIDE_CIRCUIT_BREAKER_HALT_LEVEL_1('1'),

    /**
     * Market Wide Circuit Breaker Halt Level 2
     */
    MARKET_WIDE_CIRCUIT_BREAKER_HALT_LEVEL_2('2'),

    /**
     * Market Wide Circuit Breaker Halt Level 3
     */
    MARKET_WIDE_CIRCUIT_BREAKER_HALT_LEVEL_3('3');

    private static final HaltCondition[] BY_WIRE = new HaltCondition[256];

    static {
        for (HaltCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    HaltCondition(char wire) {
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
    public static HaltCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
