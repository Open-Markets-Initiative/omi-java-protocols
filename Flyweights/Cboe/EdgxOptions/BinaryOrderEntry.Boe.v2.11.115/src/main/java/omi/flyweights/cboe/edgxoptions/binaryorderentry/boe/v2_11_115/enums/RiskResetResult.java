package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * &lt;space&gt; = Ignored; exceeds 1 reset per 100 milliseconds C = Rejected; exceeds Custom Group ID limit D = Rejected; automatic risk resets are disabled E = Rejected; empty ResetRisk field F = Rejected; exceeds firm reset limit I = Rejected; incorrect data center M = Rejected; invalid matching unit S = Rejected; exceeds risk root reset limit U = Rejected; invalid RiskRoot Y = Success c = Rejected; invalid EFID/ClearingFirm y = Rejected; in replay Additional reject values may be added in the future with no notice.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RiskResetResult {

    /**
     * Ignored; exceeds 1 reset per 100 milliseconds
     */
    IGNORED(' '),

    /**
     * Rejected; exceeds Custom Group ID limit
     */
    REJECTED_EXCEEDS_CUSTOM_GROUP_ID_LIMIT('C'),

    /**
     * Rejected; automatic risk resets are disabled
     */
    REJECTED_AUTOMATIC_RISK_RESETS_ARE_DISABLED('D'),

    /**
     * Rejected; empty ResetRisk field
     */
    REJECTED_EMPTY_RESETRISK_FIELD('E'),

    /**
     * Rejected; exceeds firm reset limit
     */
    REJECTED_EXCEEDS_FIRM_RESET_LIMIT('F'),

    /**
     * Rejected; incorrect data center
     */
    REJECTED_INCORRECT_DATA_CENTER('I'),

    /**
     * Rejected; invalid matching unit
     */
    REJECTED_INVALID_MATCHING_UNIT('M'),

    /**
     * Rejected; exceeds risk root reset limit
     */
    REJECTED_EXCEEDS_RISK_ROOT_RESET_LIMIT('S'),

    /**
     * Rejected; invalid RiskRoot
     */
    REJECTED_INVALID_RISKROOT('U'),

    /**
     * Success
     */
    SUCCESS('Y'),

    /**
     * Rejected; invalid EFID/ClearingFirm
     */
    REJECTED_INVALID_EFID_CLEARINGFIRM('c'),

    /**
     * Rejected; in replay Additional reject values may be added in the future with no notice.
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
