package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums;

/**
 * xRolling reference financing seller rate
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum XRollingReferenceSellerRate {

    /**
     * € Str
     */
    _STR('S'),

    /**
     * Fis Analitics
     */
    FIS_ANALITICS('F'),

    /**
     * Meff Rate Default Value For Non Flex X Rolling
     */
    MEFF_RATE_DEFAULT_VALUE_FOR_NON_FLEX_X_ROLLING('M'),

    /**
     * Cero
     */
    CERO('0'),

    /**
     * N/A (used in FLEX, in the financing leg)
     */
    NOT_APPLICABLE(' ');

    private static final XRollingReferenceSellerRate[] BY_WIRE = new XRollingReferenceSellerRate[256];

    static {
        for (XRollingReferenceSellerRate value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    XRollingReferenceSellerRate(char wire) {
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
    public static XRollingReferenceSellerRate get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
