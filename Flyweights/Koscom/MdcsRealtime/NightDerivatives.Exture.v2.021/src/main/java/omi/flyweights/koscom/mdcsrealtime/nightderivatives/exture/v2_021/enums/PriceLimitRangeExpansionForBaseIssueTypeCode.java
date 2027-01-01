package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * A code to expand price limit range for Base Issue D: descending U: Up X: N/A.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceLimitRangeExpansionForBaseIssueTypeCode {

    /**
     * Descending
     */
    DESCENDING('D'),

    /**
     * Up
     */
    UP('U'),

    /**
     * N/A
     */
    NOT_APPLICABLE('X');

    private static final PriceLimitRangeExpansionForBaseIssueTypeCode[] BY_WIRE = new PriceLimitRangeExpansionForBaseIssueTypeCode[256];

    static {
        for (PriceLimitRangeExpansionForBaseIssueTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceLimitRangeExpansionForBaseIssueTypeCode(char wire) {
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
    public static PriceLimitRangeExpansionForBaseIssueTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
