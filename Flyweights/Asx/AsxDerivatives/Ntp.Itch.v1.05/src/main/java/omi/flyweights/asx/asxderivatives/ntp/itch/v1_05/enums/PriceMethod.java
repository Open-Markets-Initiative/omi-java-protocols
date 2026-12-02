package omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.enums;

/**
 * Pricing method
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceMethod {

    /**
     * Leg ratios are used to calculate the net price
     */
    NET_PRICE((short) 0),

    /**
     * leg ratios greater than 1 do not affect the net price calculation
     */
    YIELD_DIFFERENCE((short) 2),

    /**
     * first leg is fixed price, remaining legs are net price
     */
    INDIVIDUAL((short) 3),

    /**
     * legs are same side, i.e. bid buys all legs or ask sells all legs
     */
    AVERAGE_PRICE((short) 4);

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
