package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.enums;

/**
 * tradingCapacityCross
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingCapacityCross {

    /**
     * Dealing_on_own_account
     */
    DEALING_ON_OWN_ACCOUNT((short) 1),

    /**
     * Matched_principal
     */
    MATCHED_PRINCIPAL((short) 2),

    /**
     * Any_other_capacity
     */
    ANY_OTHER_CAPACITY((short) 3),

    /**
     * tradingCapacityCross
     */
    NO_VALUE((short) 255);

    private static final TradingCapacityCross[] BY_WIRE = new TradingCapacityCross[256];

    static {
        for (TradingCapacityCross value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingCapacityCross(short wire) {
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
    public static TradingCapacityCross get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
