package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * tradingCapacity
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingCapacity {

    /**
     * Own account
     */
    DEAL((short) 0),

    /**
     * Matched principal
     */
    MTCH((short) 1),

    /**
     * Any other capacity
     */
    AOTC((short) 2),

    /**
     * tradingCapacity
     */
    NO_VALUE((short) 255);

    private static final TradingCapacity[] BY_WIRE = new TradingCapacity[256];

    static {
        for (TradingCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingCapacity(short wire) {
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
    public static TradingCapacity get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
