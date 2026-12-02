package omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.enums;

/**
 * New field added to capture if an order was submitted for market making obligation or not. Applicable only for EU fixed income markets
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LiquidityFlag {

    /**
     * New field added to capture if an order was submitted for market making obligation or not. Applicable only for EU fixed income markets
     */
    NO_VALUE((short) 255),

    /**
     * False, No
     */
    FALSE((short) 0),

    /**
     * True, Yes
     */
    TRUE((short) 1);

    private static final LiquidityFlag[] BY_WIRE = new LiquidityFlag[256];

    static {
        for (LiquidityFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LiquidityFlag(short wire) {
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
    public static LiquidityFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
