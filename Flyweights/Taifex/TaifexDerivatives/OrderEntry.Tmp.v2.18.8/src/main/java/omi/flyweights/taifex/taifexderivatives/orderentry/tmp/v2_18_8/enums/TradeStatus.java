package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums;

/**
 * Trade status, referring to Trade Session Status.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeStatus {

    /**
     * Unknown
     */
    UNKNOWN((short) 0),

    /**
     * Halted
     */
    HALTED((short) 1),

    /**
     * Open
     */
    OPEN((short) 2),

    /**
     * Closed
     */
    CLOSED((short) 3),

    /**
     * Pre Open
     */
    PRE_OPEN((short) 4),

    /**
     * Non Cancel Period
     */
    NON_CANCEL_PERIOD((short) 5);

    private static final TradeStatus[] BY_WIRE = new TradeStatus[256];

    static {
        for (TradeStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeStatus(short wire) {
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
    public static TradeStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
