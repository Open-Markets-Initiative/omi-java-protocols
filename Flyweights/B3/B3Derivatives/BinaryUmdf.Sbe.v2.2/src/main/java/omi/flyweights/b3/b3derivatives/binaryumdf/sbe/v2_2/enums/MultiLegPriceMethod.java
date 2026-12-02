package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_2.enums;

/**
 * multiLegPriceMethod
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MultiLegPriceMethod {

    /**
     * Net Price.
     */
    NET_PRICE((short) 0),

    /**
     * Reversed Net Price.
     */
    REVERSED_NET_PRICE((short) 1),

    /**
     * Yield Difference.
     */
    YIELD_DIFFERENCE((short) 2),

    /**
     * Individual.
     */
    INDIVIDUAL((short) 3),

    /**
     * Contract Weighted Average Price.
     */
    CONTRACT_WEIGHTED_AVERAGE_PRICE((short) 4),

    /**
     * Multiplied Price.
     */
    MULTIPLIED_PRICE((short) 5),

    /**
     * multiLegPriceMethod
     */
    NO_VALUE((short) 255);

    private static final MultiLegPriceMethod[] BY_WIRE = new MultiLegPriceMethod[256];

    static {
        for (MultiLegPriceMethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MultiLegPriceMethod(short wire) {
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
    public static MultiLegPriceMethod get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
