package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Trade Condition.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeCondition {

    /**
     * No Condition
     */
    NO_CONDITION((short) 0),

    /**
     * Internal Trade/Crossing
     */
    INTERNAL_TRADE_CROSSING((short) 2),

    /**
     * Buy Write (Equity/Derivative Combination)
     */
    BUY_WRITE((short) 8),

    /**
     * Buy Write (Equity/Derivative Combination) which is an Internal Trade/Crossing
     */
    BUY_WRITE_INTERNAL_TRADE_CROSSING((short) 10);

    private static final TradeCondition[] BY_WIRE = new TradeCondition[256];

    static {
        for (TradeCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeCondition(short wire) {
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
    public static TradeCondition get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
