package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums;

/**
 * &lt;space&gt; = Ignored; exceeds 1 reset per second Y = Success F = Rejected; exceeds firm reset limit C = Rejected; exceeds Custom Group ID limit E = Rejected; empty ResetRisk field I = Rejected; Incorrect data center S = Rejected; exceeds product level reset limit U = Rejected; invalid RiskRoot c = Rejected; invalid EFID/ClearingFirm
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RiskResetResult {

    /**
     * Ignored; exceeds 1 reset per second
     */
    IGNORED(' '),

    /**
     * Success
     */
    SUCCESS('Y'),

    /**
     * Rejected; exceeds firm reset limit
     */
    REJECTED_EXCEEDS_FIRM_RESET_LIMIT('F'),

    /**
     * Rejected; exceeds Custom Group ID limit
     */
    REJECTED_EXCEEDS_CUSTOM_GROUP_ID_LIMIT('C'),

    /**
     * Rejected; empty ResetRisk field
     */
    REJECTED_EMPTY_RESETRISK_FIELD('E'),

    /**
     * Rejected; Incorrect data center
     */
    REJECTED_INCORRECT_DATA_CENTER('I'),

    /**
     * Rejected; exceeds product level reset limit
     */
    REJECTED_EXCEEDS_PRODUCT_LEVEL_RESET_LIMIT('S'),

    /**
     * Rejected; invalid RiskRoot
     */
    REJECTED_INVALID_RISKROOT('U'),

    /**
     * Rejected; invalid EFID/ClearingFirm
     */
    REJECTED_INVALID_EFID_OR_CLEARINGFIRM('c'),

    /**
     * Rejected; in replay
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
