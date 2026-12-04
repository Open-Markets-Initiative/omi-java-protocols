package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.enums;

/**
 * Current trading status of the security.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingStatus {

    /**
     * Pre Open
     */
    PRE_OPEN((short) 1),

    /**
     * Trading
     */
    TRADING((short) 2),

    /**
     * Halt
     */
    HALT((short) 3),

    /**
     * Operational Halt
     */
    OPERATIONAL_HALT((short) 4),

    /**
     * Closed
     */
    CLOSED((short) 5);

    private static final TradingStatus[] BY_WIRE = new TradingStatus[256];

    static {
        for (TradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingStatus(short wire) {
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
    public static TradingStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
