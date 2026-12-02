package omi.flyweights.siac.opra.output.obi.v4_0.enums;

/**
 * Represents the first price paid for an option during the trading day.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PremiumPriceDenominatorCode {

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
