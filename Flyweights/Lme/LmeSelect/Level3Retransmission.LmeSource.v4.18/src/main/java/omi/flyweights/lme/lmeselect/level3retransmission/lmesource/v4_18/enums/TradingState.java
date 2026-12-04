package omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.enums;

/**
 * Trading State.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingState {

    /**
     * Pre Open
     */
    PRE_OPEN((short) 1),

    /**
     * Open
     */
    OPEN((short) 2),

    /**
     * Post Trade
     */
    POST_TRADE((short) 3),

    /**
     * Close
     */
    CLOSE((short) 4),

    /**
     * Technical Halt
     */
    TECHNICAL_HALT((short) 6);

    private static final TradingState[] BY_WIRE = new TradingState[256];

    static {
        for (TradingState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingState(short wire) {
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
    public static TradingState get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
