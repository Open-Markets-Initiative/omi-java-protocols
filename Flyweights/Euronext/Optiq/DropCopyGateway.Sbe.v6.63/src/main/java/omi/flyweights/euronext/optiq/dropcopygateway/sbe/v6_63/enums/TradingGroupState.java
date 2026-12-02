package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_63.enums;

/**
 * tradingGroupState
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingGroupState {

    /**
     * Scheduled
     */
    SCHEDULED((short) 0),

    /**
     * Halted
     */
    HALTED((short) 1);

    private static final TradingGroupState[] BY_WIRE = new TradingGroupState[256];

    static {
        for (TradingGroupState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingGroupState(short wire) {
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
    public static TradingGroupState get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
