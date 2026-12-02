package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums;

/**
 * "B" for ByPass order, " " default.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeAttribute {

    /**
     * By Pass Order
     */
    BY_PASS_ORDER('B'),

    /**
     * Default
     */
    DEFAULT(' ');

    private static final TradeAttribute[] BY_WIRE = new TradeAttribute[256];

    static {
        for (TradeAttribute value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeAttribute(char wire) {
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
    public static TradeAttribute get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
