package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums;

/**
 * 3rd character: price improvement for Cboe Periodic Auction Book (BP, BL and BM) limit orders only
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceImprovement {

    /**
     * None (implied if 3rd char is not specified)
     */
    NONE('N'),

    /**
     * Limit (1-tick inside the limit price)
     */
    LIMIT('L'),

    /**
     * Far-touch (least aggressive of 1-tick inside the EBBO far-touch or limit price)
     */
    FAR_TOUCH('T'),

    /**
     * Both (least aggressive of 1-tick inside far-touch or 1-tick inside limit)
     */
    BOTH('B');

    private static final PriceImprovement[] BY_WIRE = new PriceImprovement[256];

    static {
        for (PriceImprovement value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceImprovement(char wire) {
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
    public static PriceImprovement get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
