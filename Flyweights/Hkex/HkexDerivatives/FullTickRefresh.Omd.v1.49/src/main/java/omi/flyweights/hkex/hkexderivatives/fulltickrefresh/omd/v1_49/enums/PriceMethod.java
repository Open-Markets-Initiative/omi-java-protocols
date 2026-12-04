package omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v1_49.enums;

/**
 * Specifics the pricing method used for the combo series
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceMethod {

    /**
     * Not Available
     */
    NOT_AVAILABLE((short) 0),

    /**
     * Net Price
     */
    NET_PRICE((short) 1),

    /**
     * Net Value
     */
    NET_VALUE((short) 2);

    private static final PriceMethod[] BY_WIRE = new PriceMethod[256];

    static {
        for (PriceMethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceMethod(short wire) {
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
    public static PriceMethod get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
