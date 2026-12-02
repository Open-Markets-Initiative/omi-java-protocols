package omi.flyweights.siac.opra.output.obi.v6_2.enums;

/**
 * The Strike Price Denominator Code field indicates the position of the floating decimal point within the Strike Price field.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StrikePriceDenominatorCode {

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
     * No Fraction
     */
    NO_FRACTION('I');

    private static final StrikePriceDenominatorCode[] BY_WIRE = new StrikePriceDenominatorCode[256];

    static {
        for (StrikePriceDenominatorCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StrikePriceDenominatorCode(char wire) {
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
    public static StrikePriceDenominatorCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
