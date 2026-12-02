package omi.flyweights.eurex.t7.eti.fbe.v13_0.enums;

/**
 * Defines the HedgeType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum HedgeType {

    /**
     * Duration Hedge
     */
    DURATION_HEDGE((short) 0),

    /**
     * Nominal Hedge
     */
    NOMINAL_HEDGE((short) 1),

    /**
     * Price Factor Hedge
     */
    PRICE_FACTOR_HEDGE((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final HedgeType[] BY_WIRE = new HedgeType[256];

    static {
        for (HedgeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    HedgeType(short wire) {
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
    public static HedgeType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
