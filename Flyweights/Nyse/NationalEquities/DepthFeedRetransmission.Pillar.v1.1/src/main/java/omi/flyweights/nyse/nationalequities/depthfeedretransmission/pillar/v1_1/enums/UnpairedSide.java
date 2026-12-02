package omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_1.enums;

/**
 * For NYSE only, the side of the Unpaired Qty
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnpairedSide {

    /**
     * Buy Side
     */
    BUY_SIDE('B'),

    /**
     * Sell Side
     */
    SELL_SIDE('S'),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' ');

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
