package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_87.enums;

/**
 * O = Would open, Q = Need quote to open, B = Need more buyers (C1 Only), S = Need more sellers (C1 Only), C = Crossed Composite Market.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpeningCondition {

    /**
     * Would Open
     */
    WOULD_OPEN('O'),

    /**
     * Need Quote To Open
     */
    NEED_QUOTE_TO_OPEN('Q'),

    /**
     * Need More Buyers
     */
    NEED_MORE_BUYERS('B'),

    /**
     * Need More Sellers
     */
    NEED_MORE_SELLERS('S'),

    /**
     * Crossed Composite Market
     */
    CROSSED_COMPOSITE_MARKET('C');

    private static final OpeningCondition[] BY_WIRE = new OpeningCondition[256];

    static {
        for (OpeningCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpeningCondition(char wire) {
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
    public static OpeningCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
