package omi.flyweights.memx.memxequities.memo.sbe.v1_9.enums;

/**
 * Side of order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SideOptional {

    /**
     * Buy
     */
    BUY((short) 1),

    /**
     * Sell
     */
    SELL((short) 2),

    /**
     * SellShort
     */
    SELL_SHORT((short) 3),

    /**
     * SellShortExempt
     */
    SELL_SHORT_EXEMPT((short) 4),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255),

    /**
     * Side
     */
    NO_VALUE((short) 255);

    private static final SideOptional[] BY_WIRE = new SideOptional[256];

    static {
        for (SideOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SideOptional(short wire) {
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
    public static SideOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
