package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Investment caution Bond Type Code 0: N/A 1: Designation Alert 2: Designation.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InvestmentCautionBondTypeCode {

    /**
     * N/A
     */
    NOT_APPLICABLE('0'),

    /**
     * Designation Alert
     */
    DESIGNATION_ALERT('1'),

    /**
     * Designation
     */
    DESIGNATION('2');

    private static final InvestmentCautionBondTypeCode[] BY_WIRE = new InvestmentCautionBondTypeCode[256];

    static {
        for (InvestmentCautionBondTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InvestmentCautionBondTypeCode(char wire) {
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
    public static InvestmentCautionBondTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
