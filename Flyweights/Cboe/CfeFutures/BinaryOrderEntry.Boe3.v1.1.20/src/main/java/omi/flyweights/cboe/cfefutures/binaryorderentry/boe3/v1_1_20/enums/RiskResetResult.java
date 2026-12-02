package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_20.enums;

/**
 * Result of risk rest
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RiskResetResult {

    /**
     * Ignored
     */
    IGNORED(' '),

    /**
     * Success
     */
    SUCCESS('Y'),

    /**
     * Rejected Exceeds Firm Reset Limit
     */
    REJECTED_EXCEEDS_FIRM_RESET_LIMIT('F'),

    /**
     * Rejected Exceeds Custom Group Id
     */
    REJECTED_EXCEEDS_CUSTOM_GROUP_ID_LIMIT('C'),

    /**
     * Rejected Empty Reset Risk Field
     */
    REJECTED_EMPTY_RESET_RISK_FIELD('E'),

    /**
     * Rejected Incorrect Data Center
     */
    REJECTED_INCORRECT_DATA_CENTER('I'),

    /**
     * Rejected Exceeds Product Level Reset
     */
    REJECTED_EXCEEDS_PRODUCT_LEVEL_RESET_LIMIT('S'),

    /**
     * Rejected Invalid Risk Root
     */
    REJECTED_INVALID_RISK_ROOT('U'),

    /**
     * Rejected Invalid Efid Clearing Firm
     */
    REJECTED_INVALID_EFID_CLEARING_FIRM('c'),

    /**
     * Rejected In Replay
     */
    REJECTED_IN_REPLAY('y');

    private static final RiskResetResult[] BY_WIRE = new RiskResetResult[256];

    static {
        for (RiskResetResult value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RiskResetResult(char wire) {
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
    public static RiskResetResult get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
