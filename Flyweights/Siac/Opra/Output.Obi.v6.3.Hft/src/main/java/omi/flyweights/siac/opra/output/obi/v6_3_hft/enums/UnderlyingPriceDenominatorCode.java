package omi.flyweights.siac.opra.output.obi.v6_3_hft.enums;

/**
 * The Underlying Price Denominator Code field indicates the position of the floating decimal point within the Underlying Price field.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnderlyingPriceDenominatorCode {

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
     * 100,000,000
     */
    HUNDRED_MILLION('H'),

    /**
     * No Fraction
     */
    NO_FRACTION('I');

    private static final UnderlyingPriceDenominatorCode[] BY_WIRE = new UnderlyingPriceDenominatorCode[256];

    static {
        for (UnderlyingPriceDenominatorCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnderlyingPriceDenominatorCode(char wire) {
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
    public static UnderlyingPriceDenominatorCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
