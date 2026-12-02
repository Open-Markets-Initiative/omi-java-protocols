package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * liquidityProvision
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LiquidityProvision {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * liquidityProvision
     */
    NO_VALUE((short) 255);

    private static final LiquidityProvision[] BY_WIRE = new LiquidityProvision[256];

    static {
        for (LiquidityProvision value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LiquidityProvision(short wire) {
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
    public static LiquidityProvision get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
