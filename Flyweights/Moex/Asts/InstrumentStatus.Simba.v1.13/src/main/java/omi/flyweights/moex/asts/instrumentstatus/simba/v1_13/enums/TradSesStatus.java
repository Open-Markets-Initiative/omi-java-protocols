package omi.flyweights.moex.asts.instrumentstatus.simba.v1_13.enums;

/**
 * TradSesStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradSesStatus {

    /**
     * Connection to trading system established
     */
    CONNECTED((short) 100),

    /**
     * Connection to trading system lost
     */
    DISCONNECTED((short) 101),

    /**
     * Connection to trading system restored. Trading system dont restarted.
     */
    RESTORED((short) 102),

    /**
     * Connection to trading system restored. Trading system restarted.
     */
    RECONNECTED((short) 103),

    /**
     * Start main trading session
     */
    START_MAIN((short) 105),

    /**
     * Stop main trading session
     */
    STOP_MAIN((short) 106),

    /**
     * Start additional trading session
     */
    START_ADDITIONAL((short) 107),

    /**
     * Stop additional trading session
     */
    STOP_ADDITIONAL((short) 108),

    /**
     * End of trading day
     */
    CLOSED((short) 109),

    /**
     * Other event
     */
    OTHER((short) 110),

    /**
     * Start morning trading session
     */
    START_MORNING((short) 111),

    /**
     * Stop morning trading session
     */
    STOP_MORNING((short) 112);

    private static final TradSesStatus[] BY_WIRE = new TradSesStatus[256];

    static {
        for (TradSesStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradSesStatus(short wire) {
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
    public static TradSesStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
