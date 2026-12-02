package omi.flyweights.eurex.t7.eobi.fbe.v8_0.enums;

/**
 * Defines the TradeCondition values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeCondition {

    /**
     * Implied Trade
     */
    IMPLIED_TRADE((short) 1),

    /**
     * Final Price of Session (V)
     */
    SPECIAL_AUCTION_PRICE((short) 86),

    /**
     * Out of sequence
     */
    OUT_OF_SEQUENCE((short) 107),

    /**
     * Systematic Internalizer (AZ)
     */
    SYSTEMATIC_INTERNALIZER((short) 153),

    /**
     * Midpoint price (BB)
     */
    MIDPOINT_PRICE((short) 155),

    /**
     * Traded Before Issue Date (BC)
     */
    TRADED_BEFORE_ISSUE_DATE((short) 156),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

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
