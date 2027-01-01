package omi.flyweights.siac.opra.output.obi.v6_1.enums;

/**
 * The following Denominator Codes are used for all Denominator Code fields. These are Best Bid Price Denominator Code, Best Offer Price Denominator Code, Index Value Denominator Code, Premium Price Denominator Code, Strike Price Denominator Code, and Underlying Price Denominator Code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DenominatorCode {

    /**
     * Ten
     */
    TEN('A'),

    /**
     * Hundred
     */
    HUNDRED('B'),

    /**
     * Thousand
     */
    THOUSAND('C'),

    /**
     * Ten Thousand
     */
    TEN_THOUSAND('D'),

    /**
     * Hundred Thousand
     */
    HUNDRED_THOUSAND('E'),

    /**
     * Million
     */
    MILLION('F'),

    /**
     * Ten Million
     */
    TEN_MILLION('G'),

    /**
     * Hundred Million
     */
    HUNDRED_MILLION('H'),

    /**
     * No Fraction
     */
    NO_FRACTION('I');

    private static final DenominatorCode[] BY_WIRE = new DenominatorCode[256];

    static {
        for (DenominatorCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DenominatorCode(char wire) {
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
    public static DenominatorCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
