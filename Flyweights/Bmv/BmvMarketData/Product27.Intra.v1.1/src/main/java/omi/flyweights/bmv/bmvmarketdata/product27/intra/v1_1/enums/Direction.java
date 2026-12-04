package omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.enums;

/**
 * C- Purchase V- Sale
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Direction {

    /**
     * Buy
     */
    BUY('C'),

    /**
     * Sell
     */
    SELL('V');

    private static final Direction[] BY_WIRE = new Direction[256];

    static {
        for (Direction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Direction(char wire) {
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
    public static Direction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
