package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.enums;

/**
 * Trade Sub Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeSubType {

    /**
     * Continuous Match
     */
    CONTINUOUS_MATCH((short) 0),

    /**
     * Opening Uncross
     */
    OPENING_UNCROSS((short) 1),

    /**
     * Block Trade
     */
    BLOCK_TRADE((short) 2);

    private static final TradeSubType[] BY_WIRE = new TradeSubType[256];

    static {
        for (TradeSubType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeSubType(short wire) {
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
    public static TradeSubType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
