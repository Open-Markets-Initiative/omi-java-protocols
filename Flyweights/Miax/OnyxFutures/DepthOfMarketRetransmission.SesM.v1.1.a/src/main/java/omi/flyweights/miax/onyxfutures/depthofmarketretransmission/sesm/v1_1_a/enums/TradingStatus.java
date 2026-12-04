package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_a.enums;

/**
 * 1 - Pre-Open 2 - Opening Freeze 3 - Trading 4 - Halt 5 - Operational Halt 6 - Closed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingStatus {

    /**
     * Pre Open
     */
    PRE_OPEN((short) 1),

    /**
     * Opening Freeze
     */
    OPENING_FREEZE((short) 2),

    /**
     * Trading
     */
    TRADING((short) 3),

    /**
     * Halt
     */
    HALT((short) 4),

    /**
     * Operational Halt
     */
    OPERATIONAL_HALT((short) 5),

    /**
     * Closed
     */
    CLOSED((short) 6);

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
