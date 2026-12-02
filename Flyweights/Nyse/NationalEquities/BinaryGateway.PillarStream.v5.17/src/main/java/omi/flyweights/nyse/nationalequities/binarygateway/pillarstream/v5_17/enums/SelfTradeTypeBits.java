package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Self-trade prevention setting: 0=Use default/Cancel Newest, 1=No STP, 2=Cancel Newest, 3=Cancel Oldest, 4=Cancel Both, 5=Cancel Decrement.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SelfTradeTypeBits {

    /**
     * Use default for all DBK GUI streams - Cancel Newest
     */
    DEFAULT_CANCEL_NEWEST((short) 0),

    /**
     * No Self Trade Prevention
     */
    NO_SELF_TRADE_PREVENTION((short) 1),

    /**
     * Cancel Newest
     */
    CANCEL_NEWEST((short) 2),

    /**
     * Cancel Oldest
     */
    CANCEL_OLDEST((short) 3),

    /**
     * Cancel Both
     */
    CANCEL_BOTH((short) 4),

    /**
     * Cancel Decrement
     */
    CANCEL_DECREMENT((short) 5);

    private static final SelfTradeTypeBits[] BY_WIRE = new SelfTradeTypeBits[256];

    static {
        for (SelfTradeTypeBits value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SelfTradeTypeBits(short wire) {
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
    public static SelfTradeTypeBits get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
