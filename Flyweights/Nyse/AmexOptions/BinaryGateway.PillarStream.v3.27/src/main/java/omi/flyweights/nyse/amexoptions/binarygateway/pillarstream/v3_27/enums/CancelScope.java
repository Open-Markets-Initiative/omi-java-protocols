package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums;

/**
 * Specifies whether orders, quotes, or both are affected
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CancelScope {

    /**
     * Cancel orders only
     */
    ORDERS_ONLY((short) 0),

    /**
     * Cancel options market maker quotes only
     */
    QUOTES_ONLY((short) 1),

    /**
     * Cancel both orders and market maker quotes
     */
    ORDERS_AND_QUOTES((short) 2);

    private static final CancelScope[] BY_WIRE = new CancelScope[256];

    static {
        for (CancelScope value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CancelScope(short wire) {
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
    public static CancelScope get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
