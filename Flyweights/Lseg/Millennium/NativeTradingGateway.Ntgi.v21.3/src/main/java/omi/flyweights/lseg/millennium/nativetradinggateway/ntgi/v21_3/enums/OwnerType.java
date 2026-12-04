package omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums;

/**
 * Optional identification (non-public).
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OwnerType {

    /**
     * Default
     */
    DEFAULT((short) 0),

    /**
     * Retail Investor
     */
    RETAIL_INVESTOR((short) 1),

    /**
     * Retail Liquidity Provider
     */
    RETAIL_LIQUIDITY_PROVIDER((short) 2);

    private static final OwnerType[] BY_WIRE = new OwnerType[256];

    static {
        for (OwnerType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OwnerType(short wire) {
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
    public static OwnerType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
