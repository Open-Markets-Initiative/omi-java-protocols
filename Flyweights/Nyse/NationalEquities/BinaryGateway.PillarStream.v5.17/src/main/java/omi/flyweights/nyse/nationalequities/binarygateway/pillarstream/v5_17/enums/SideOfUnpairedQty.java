package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * SideOfUnpairedQty enum
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SideOfUnpairedQty {

    /**
     * Paired
     */
    PAIRED((short) 0),

    /**
     * Buy side not paired
     */
    BUY_NOT_PAIRED((short) 1),

    /**
     * Sell side not paired
     */
    SELL_NOT_PAIRED((short) 2);

    private static final SideOfUnpairedQty[] BY_WIRE = new SideOfUnpairedQty[256];

    static {
        for (SideOfUnpairedQty value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SideOfUnpairedQty(short wire) {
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
    public static SideOfUnpairedQty get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
