package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v1_47.enums;

/**
 * Trade State
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeState {

    /**
     * The trade has been deleted
     */
    GIVEN_UP_TRADE((short) 1),

    /**
     * The trade has been rectified
     */
    RECTIFIED((short) 2),

    /**
     * Normal
     */
    DELETED((short) 3);

    private static final TradeState[] BY_WIRE = new TradeState[256];

    static {
        for (TradeState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeState(short wire) {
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
    public static TradeState get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
