package omi.flyweights.siac.cts.output.cta.v1_91.enums;

/**
 * Denotes the reason for the Opening Delay or Trading Halt
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HaltReason {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * News Dissemination
     */
    NEWS_DISSEMINATION('D'),

    /**
     * Order Imbalance
     */
    ORDER_IMBALANCE('I'),

    /**
     * Limit Up Limit Down Trading Pause
     */
    LIMIT_UP_LIMIT_DOWN_TRADING_PAUSE('M'),

    /**
     * News Pending
     */
    NEWS_PENDING('P'),

    /**
     * Operational
     */
    OPERATIONAL('X'),

    /**
     * Subpenny Trading
     */
    SUBPENNY_TRADING('Y'),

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
