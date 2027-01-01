package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Investment Precaution Issue.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InvestmentPrecautionIssue {

    /**
     * Y
     */
    YES('Y'),

    /**
     * N
     */
    NO('N');

    private static final InvestmentPrecautionIssue[] BY_WIRE = new InvestmentPrecautionIssue[256];

    static {
        for (InvestmentPrecautionIssue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InvestmentPrecautionIssue(char wire) {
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
    public static InvestmentPrecautionIssue get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
