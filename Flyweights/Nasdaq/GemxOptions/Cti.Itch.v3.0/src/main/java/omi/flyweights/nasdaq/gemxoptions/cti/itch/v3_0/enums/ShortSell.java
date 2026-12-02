package omi.flyweights.nasdaq.gemxoptions.cti.itch.v3_0.enums;

/**
 * Short sell for a stock leg: Y = Short Sale, N = Not a Short Sale, E = Short Sale Exempt, space = Not Applicable (Not a Stock Leg)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortSell {

    /**
     * Short Sale
     */
    SHORT_SALE('Y'),

    /**
     * Not a Short Sale
     */
    NOT_A_SHORT_SALE('N'),

    /**
     * Short Sale Exempt
     */
    SHORT_SALE_EXEMPT('E'),

    /**
     * Not Applicable (Not a Stock Leg)
     */
    NOT_APPLICABLE(' ');

    private static final ShortSell[] BY_WIRE = new ShortSell[256];

    static {
        for (ShortSell value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ShortSell(char wire) {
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
    public static ShortSell get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
