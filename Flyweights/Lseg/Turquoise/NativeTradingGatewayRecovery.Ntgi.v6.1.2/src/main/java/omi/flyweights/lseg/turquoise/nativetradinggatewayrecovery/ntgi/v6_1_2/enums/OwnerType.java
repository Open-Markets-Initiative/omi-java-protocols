package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

/**
 * Denotes whether the order is originated from a retail investor, retail liquidity provider or not.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OwnerType {

    /**
     * Non Retail
     */
    NON_RETAIL((short) 0),

    /**
     * Retail
     */
    RETAIL((short) 1),

    /**
     * Retail Lp
     */
    RETAIL_LP((short) 2);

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
