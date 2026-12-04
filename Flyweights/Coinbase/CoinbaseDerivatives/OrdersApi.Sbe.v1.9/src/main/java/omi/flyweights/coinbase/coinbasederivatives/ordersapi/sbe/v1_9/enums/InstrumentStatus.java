package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.enums;

/**
 * status
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentStatus {

    /**
     * PRE_OPEN
     */
    PRE_OPEN((short) 1),

    /**
     * PRE_OPEN_NO_CANCEL
     */
    PRE_OPEN_NO_CANCEL((short) 2),

    /**
     * READY_TO_TRADE
     */
    READY_TO_TRADE((short) 3),

    /**
     * TRADING_HALT
     */
    TRADING_HALT((short) 4),

    /**
     * CLOSE
     */
    CLOSE((short) 5),

    /**
     * POST_CLOSE
     */
    POST_CLOSE((short) 6),

    /**
     * TRADING_PAUSE
     */
    TRADING_PAUSE((short) 7);

    private static final InstrumentStatus[] BY_WIRE = new InstrumentStatus[256];

    static {
        for (InstrumentStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    InstrumentStatus(short wire) {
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
    public static InstrumentStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
