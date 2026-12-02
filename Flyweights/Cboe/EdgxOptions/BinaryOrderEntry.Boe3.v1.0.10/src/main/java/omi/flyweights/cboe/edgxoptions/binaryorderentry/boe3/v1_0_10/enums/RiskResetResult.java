package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums;

/**
 * &lt;space&gt; = Ignored; exceeds 1 reset per 100 milliseconds
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RiskResetResult {

    /**
     * Ignored
     */
    IGNORED(' '),

    /**
     * Rejected Exceeds Custom Group Id Limit
     */
    REJECTED_EXCEEDS_CUSTOM_GROUP_ID_LIMIT('C'),

    /**
     * Rejected Automatic Risk Resets Are Disabled
     */
    REJECTED_AUTOMATIC_RISK_RESETS_ARE_DISABLED('D'),

    /**
     * Rejected Empty Reset Risk Field
     */
    REJECTED_EMPTY_RESET_RISK_FIELD('E'),

    /**
     * Rejected Exceeds Firm Reset Limit
     */
    REJECTED_EXCEEDS_FIRM_RESET_LIMIT('F'),

    /**
     * Rejected Incorrect Data Center
     */
    REJECTED_INCORRECT_DATA_CENTER('I'),

    /**
     * Rejected Invalid Matching Unit
     */
    REJECTED_INVALID_MATCHING_UNIT('M'),

    /**
     * Rejected Exceeds Risk Root Reset Limit
     */
    REJECTED_EXCEEDS_RISK_ROOT_RESET_LIMIT('S'),

    /**
     * Rejected Invalid Risk Root
     */
    REJECTED_INVALID_RISK_ROOT('U'),

    /**
     * Success
     */
    SUCCESS('Y'),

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
