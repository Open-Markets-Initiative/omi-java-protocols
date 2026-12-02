package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.enums;

/**
 * priceBandMidpointPriceType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceBandMidpointPriceType {

    /**
     * Last traded price.
     */
    LAST_TRADED_PRICE((short) 0),

    /**
     * Complementary last price.
     */
    COMPLEMENTARY_LAST_PRICE((short) 1),

    /**
     * Theoretical Price.
     */
    THEORETICAL_PRICE((short) 2),

    /**
     * priceBandMidpointPriceType
     */
    NO_VALUE((short) 255);

    private static final PriceBandMidpointPriceType[] BY_WIRE = new PriceBandMidpointPriceType[256];

    static {
        for (PriceBandMidpointPriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceBandMidpointPriceType(short wire) {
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
    public static PriceBandMidpointPriceType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
