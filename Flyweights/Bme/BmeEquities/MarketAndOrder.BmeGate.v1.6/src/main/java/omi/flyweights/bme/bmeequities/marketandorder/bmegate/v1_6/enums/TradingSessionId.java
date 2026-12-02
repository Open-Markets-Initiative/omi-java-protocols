package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Trading mode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionId {

    /**
     * Continuous Trading
     */
    CONTINUOUS_TRADING((short) 100),

    /**
     * Fixing
     */
    FIXING((short) 101),

    /**
     * Block Trades
     */
    BLOCK_TRADES((short) 102),

    /**
     * Special Operations
     */
    SPECIAL_OPERATIONS((short) 103),

    /**
     * Positions At Net Asset Value
     */
    POSITIONS_AT_NET_ASSET_VALUE((short) 104),

    /**
     * Fixing Funds
     */
    FIXING_FUNDS((short) 113),

    /**
     * Single Fixing
     */
    SINGLE_FIXING((short) 119);

    private static final TradingSessionId[] BY_WIRE = new TradingSessionId[256];

    static {
        for (TradingSessionId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingSessionId(short wire) {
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
    public static TradingSessionId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
