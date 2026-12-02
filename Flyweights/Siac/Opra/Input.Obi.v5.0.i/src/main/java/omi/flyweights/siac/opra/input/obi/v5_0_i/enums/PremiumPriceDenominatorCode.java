package omi.flyweights.siac.opra.input.obi.v5_0_i.enums;

/**
 * Indicates the position of the floating decimal point within the Premium Price field.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PremiumPriceDenominatorCode {

    /**
     * 10
     */
    TEN('A'),

    /**
     * 100
     */
    HUNDRED('B'),

    /**
     * 1,000
     */
    THOUSAND('C'),

    /**
     * 10,000
     */
    TEN_THOUSAND('D'),

    /**
     * 100,000
     */
    HUNDRED_THOUSAND('E'),

    /**
     * 1,000,000
     */
    MILLION('F'),

    /**
     * 10,000,000
     */
    TEN_MILLION('G'),

    /**
     * No Fraction
     */
    NO_FRACTION('I');

    private static final PremiumPriceDenominatorCode[] BY_WIRE = new PremiumPriceDenominatorCode[256];

    static {
        for (PremiumPriceDenominatorCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PremiumPriceDenominatorCode(char wire) {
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
    public static PremiumPriceDenominatorCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
