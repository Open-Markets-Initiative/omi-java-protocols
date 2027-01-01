package omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_3.enums;

/**
 * Result of a Reset Risk request
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RiskResetResult {

    /**
     * Sent to the matching units; it does not mean a lockout was in place
     */
    SENT('Y'),

    /**
     * No release was requested (no F or S, or C without a RiskGroupID), an identical request within one second, or the order handler is not ready
     */
    NOT_SENT(' '),

    /**
     * RiskReset is empty
     */
    EMPTY_RESET('E'),

    /**
     * Invalid ClearingFirm
     */
    INVALID_CLEARING_FIRM('c'),

    /**
     * Missing or unknown Symbol
     */
    MISSING_OR_UNKNOWN_SYMBOL('U'),

    /**
     * Invalid TargetMatchingUnit, or TargetMatchingUnit sent with S
     */
    INVALID_MATCHING_UNIT('M'),

    /**
     * ClearingFirm reset rate exceeded
     */
    CLEARING_FIRM_RESET_RATE_EXCEEDED('F'),

    /**
     * Symbol reset rate exceeded
     */
    SYMBOL_RESET_RATE_EXCEEDED('S'),

    /**
     * RiskGroupID reset rate exceeded
     */
    RISK_GROUP_ID_RESET_RATE_EXCEEDED('C'),

    /**
     * Data centre inactive
     */
    DATA_CENTRE_INACTIVE('I'),

    /**
     * Rejected during replay
     */
    REJECTED_DURING_REPLAY('y');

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
