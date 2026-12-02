package omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.enums;

/**
 * The side of the trade executed.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BuySell {

    /**
     * B = Bought
     */
    BOUGHT('B'),

    /**
     * S = Sold
     */
    SOLD('S'),

    /**
     * T = Sold Short
     */
    SOLD_SHORT('T'),

    /**
     * E = Sold Short Exempt
     */
    SOLD_SHORT_EXEMPT('E');

    private static final BuySell[] BY_WIRE = new BuySell[256];

    static {
        for (BuySell value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BuySell(char wire) {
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
    public static BuySell get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
