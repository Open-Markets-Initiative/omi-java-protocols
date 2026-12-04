package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.enums;

/**
 * Side of the quote update
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SideIndicator {

    /**
     * Buy Side
     */
    BUY_SIDE('B'),

    /**
     * Sell Side
     */
    SELL_SIDE('S');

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
