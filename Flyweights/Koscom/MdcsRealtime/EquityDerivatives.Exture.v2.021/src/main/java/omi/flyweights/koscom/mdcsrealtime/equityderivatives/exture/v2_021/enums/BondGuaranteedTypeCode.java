package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Bond_Guaranteed Type Code 1:Guaranteed 2:Partial Guaranteed 3:Collateral-backed 4:Non-Guaranteed 5:Government Guaranteed 6:Covered Bond.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BondGuaranteedTypeCode {

    /**
     * Guaranteed
     */
    GUARANTEED('1'),

    /**
     * Partial Guaranteed
     */
    PARTIAL_GUARANTEED('2'),

    /**
     * Collateral Backed
     */
    COLLATERAL_BACKED('3'),

    /**
     * Non Guaranteed
     */
    NON_GUARANTEED('4'),

    /**
     * Government Guaranteed
     */
    GOVERNMENT_GUARANTEED('5'),

    /**
     * Covered Bond
     */
    COVERED_BOND('6'),

    /**
     * Bond Guaranteed Type Code null sentinel
     */
    NO_VALUE(' ');

    private static final BondGuaranteedTypeCode[] BY_WIRE = new BondGuaranteedTypeCode[256];

    static {
        for (BondGuaranteedTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BondGuaranteedTypeCode(char wire) {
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
    public static BondGuaranteedTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
