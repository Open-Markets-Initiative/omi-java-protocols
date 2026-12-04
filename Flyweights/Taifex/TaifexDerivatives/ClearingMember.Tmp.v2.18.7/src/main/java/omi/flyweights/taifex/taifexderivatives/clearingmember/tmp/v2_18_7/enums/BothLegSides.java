package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums;

/**
 * Buy/sell code for both legs, where 0 in the first element means a single order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BothLegSides {

    /**
     * Single Order
     */
    SINGLE_ORDER((short) 0),

    /**
     * Buy
     */
    BUY((short) 1),

    /**
     * Sell
     */
    SELL((short) 2);

    private static final BothLegSides[] BY_WIRE = new BothLegSides[256];

    static {
        for (BothLegSides value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BothLegSides(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static BothLegSides get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
