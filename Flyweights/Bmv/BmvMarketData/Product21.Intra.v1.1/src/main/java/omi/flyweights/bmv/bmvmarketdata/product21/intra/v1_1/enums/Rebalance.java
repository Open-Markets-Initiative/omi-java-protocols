package omi.flyweights.bmv.bmvmarketdata.product21.intra.v1_1.enums;

/**
 * "R" if benchmark was rebalanced in this calculation date, "N" otherwise
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Rebalance {

    /**
     * Rebalanced
     */
    REBALANCED('R'),

    /**
     * Not Rebalanced
     */
    NOT_REBALANCED('N');

    private static final Rebalance[] BY_WIRE = new Rebalance[256];

    static {
        for (Rebalance value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Rebalance(char wire) {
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
    public static Rebalance get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
