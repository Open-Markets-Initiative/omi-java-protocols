package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * The original price type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OriginalPriceType {

    /**
     * Limit price
     */
    LIMIT_PRICE('L'),

    /**
     * Market
     */
    MARKET('M'),

    /**
     * At The Open
     */
    AT_THE_OPEN('O'),

    /**
     * At The Close
     */
    AT_THE_CLOSE('C');

    private static final OriginalPriceType[] BY_WIRE = new OriginalPriceType[256];

    static {
        for (OriginalPriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OriginalPriceType(char wire) {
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
    public static OriginalPriceType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
