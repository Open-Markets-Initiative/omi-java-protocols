package omi.flyweights.siac.opra.output.obi.v4_0.enums;

/**
 * The Best Offer Price Denominator Code field indicates the position of the floating decimal point within the Best Offer Price field.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BestOfferDenominatorCode {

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

    private static final BestOfferDenominatorCode[] BY_WIRE = new BestOfferDenominatorCode[256];

    static {
        for (BestOfferDenominatorCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BestOfferDenominatorCode(char wire) {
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
    public static BestOfferDenominatorCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
