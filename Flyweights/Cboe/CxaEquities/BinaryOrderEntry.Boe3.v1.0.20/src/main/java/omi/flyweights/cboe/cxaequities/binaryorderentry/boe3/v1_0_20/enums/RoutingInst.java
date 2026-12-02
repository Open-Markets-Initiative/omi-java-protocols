package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * Indicates the order is a Post Only order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoutingInst {

    /**
     * Post Only Never Take Liquidity
     */
    POST_ONLY_NEVER_TAKE_LIQUIDITY('P'),

    /**
     * only eligible to trade with opposing Farpoint
     */
    FOCUSED_NEARPOINT('F');

    private static final RoutingInst[] BY_WIRE = new RoutingInst[256];

    static {
        for (RoutingInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RoutingInst(char wire) {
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
    public static RoutingInst get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
