package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.enums;

/**
 * priceLimitType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceLimitType {

    /**
     * Price Unit.
     */
    PRICE_UNIT((short) 0),

    /**
     * Ticks.
     */
    TICKS((short) 1),

    /**
     * Percentage.
     */
    PERCENTAGE((short) 2),

    /**
     * priceLimitType
     */
    NO_VALUE((short) 255);

    private static final PriceLimitType[] BY_WIRE = new PriceLimitType[256];

    static {
        for (PriceLimitType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceLimitType(short wire) {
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
    public static PriceLimitType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
