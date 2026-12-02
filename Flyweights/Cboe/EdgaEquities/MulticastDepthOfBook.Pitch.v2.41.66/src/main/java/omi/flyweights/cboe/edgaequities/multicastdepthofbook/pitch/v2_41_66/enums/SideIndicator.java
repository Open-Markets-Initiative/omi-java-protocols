package omi.flyweights.cboe.edgaequities.multicastdepthofbook.pitch.v2_41_66.enums;

/**
 * B = Buy Order, S = Sell Order.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SideIndicator {

    /**
     * Buy Order
     */
    BUY_ORDER('B'),

    /**
     * Sell Order
     */
    SELL_ORDER('S');

    private static final SideIndicator[] BY_WIRE = new SideIndicator[256];

    static {
        for (SideIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SideIndicator(char wire) {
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
    public static SideIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
