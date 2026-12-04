package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_3.enums;

/**
 * The condition in which a trade was executed.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeSubtype {

    /**
     * Not Available
     */
    NOT_AVAILABLE((short) 0),

    /**
     * Explicit Order Vs Explicit Order
     */
    EXPLICIT_ORDER_VS_EXPLICIT_ORDER((short) 1),

    /**
     * Explicit Order Vs Implied Order
     */
    EXPLICIT_ORDER_VS_IMPLIED_ORDER((short) 2);

    private static final TradeSubtype[] BY_WIRE = new TradeSubtype[256];

    static {
        for (TradeSubtype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeSubtype(short wire) {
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
    public static TradeSubtype get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
