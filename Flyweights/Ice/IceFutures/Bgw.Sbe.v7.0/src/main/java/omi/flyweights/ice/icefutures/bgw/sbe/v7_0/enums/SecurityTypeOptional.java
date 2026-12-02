package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * securityType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityTypeOptional {

    /**
     * FUT
     */
    FUT((short) 1),

    /**
     * OPT
     */
    OPT((short) 2),

    /**
     * CommonStock
     */
    COMMON_STOCK((short) 3),

    /**
     * MLEG
     */
    MLEG((short) 4),

    /**
     * securityType
     */
    NO_VALUE((short) 255);

    private static final SecurityTypeOptional[] BY_WIRE = new SecurityTypeOptional[256];

    static {
        for (SecurityTypeOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityTypeOptional(short wire) {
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
    public static SecurityTypeOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
