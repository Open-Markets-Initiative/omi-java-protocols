package omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.enums;

/**
 * The type of the Cross order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CrossType {

    /**
     * None
     */
    NONE((short) 0),

    /**
     * Internal Cross
     */
    INTERNAL_CROSS((short) 5),

    /**
     * Basis Cross
     */
    BASIS_CROSS((short) 11),

    /**
     * Contingent Cross
     */
    CONTINGENT_CROSS((short) 12),

    /**
     * Vwap Cross
     */
    VWAP_CROSS((short) 14),

    /**
     * Regular Cross
     */
    REGULAR_CROSS((short) 15),

    /**
     * Derivative Cross
     */
    DERIVATIVE_CROSS((short) 18),

    /**
     * Closing Price Publication
     */
    CLOSING_PRICE_PUBLICATION((short) 19),

    /**
     * Net Asset Value Nav
     */
    NET_ASSET_VALUE_NAV((short) 20);

    private static final CrossType[] BY_WIRE = new CrossType[256];

    static {
        for (CrossType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CrossType(short wire) {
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
    public static CrossType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
