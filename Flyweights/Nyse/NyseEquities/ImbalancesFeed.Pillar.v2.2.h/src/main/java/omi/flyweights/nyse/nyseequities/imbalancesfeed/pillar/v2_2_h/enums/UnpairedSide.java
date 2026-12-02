package omi.flyweights.nyse.nyseequities.imbalancesfeed.pillar.v2_2_h.enums;

/**
 * The side of the Unpaired Qty
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnpairedSide {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * Buy side
     */
    BUY_SIDE('B'),

    /**
     * Sell side
     */
    SELL_SIDE('S');

    private static final UnpairedSide[] BY_WIRE = new UnpairedSide[256];

    static {
        for (UnpairedSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnpairedSide(char wire) {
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
    public static UnpairedSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
