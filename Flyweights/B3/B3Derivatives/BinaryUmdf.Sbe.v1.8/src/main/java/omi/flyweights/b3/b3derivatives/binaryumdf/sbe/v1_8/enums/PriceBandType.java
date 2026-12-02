package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.enums;

/**
 * priceBandType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceBandType {

    /**
     * Hard Limit.
     */
    HARD_LIMIT((short) 1),

    /**
     * Auction Limits.
     */
    AUCTION_LIMITS((short) 2),

    /**
     * Rejection Band.
     */
    REJECTION_BAND((short) 3),

    /**
     * Static Limits.
     */
    STATIC_LIMITS((short) 4),

    /**
     * priceBandType
     */
    NO_VALUE((short) 255);

    private static final PriceBandType[] BY_WIRE = new PriceBandType[256];

    static {
        for (PriceBandType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceBandType(short wire) {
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
    public static PriceBandType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
