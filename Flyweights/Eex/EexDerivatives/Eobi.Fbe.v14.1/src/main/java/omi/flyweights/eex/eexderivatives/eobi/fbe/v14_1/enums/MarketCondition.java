package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * Defines the MarketCondition values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketCondition {

    /**
     * Normal
     */
    NORMAL((short) 0),

    /**
     * Stressed
     */
    STRESSED((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final MarketCondition[] BY_WIRE = new MarketCondition[256];

    static {
        for (MarketCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MarketCondition(short wire) {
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
    public static MarketCondition get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
