package omi.flyweights.eurex.t7.edci.fbe.v15_0.enums;

/**
 * Defines the TradSesEvent values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradSesEvent {

    /**
     * Start of Service
     */
    START_OF_SERVICE((short) 101),

    /**
     * End of Restatement
     */
    END_OF_RESTATEMENT((short) 103),

    /**
     * End of Service
     */
    END_OF_DAY_SERVICE((short) 104),

    /**
     * End of Order book synchronization
     */
    END_OF_ORDER_BOOK_SYNCH((short) 107),

    /**
     * Start of Order book synchronization
     */
    START_OF_ORDER_BOOK_SYNCH((short) 108),

    /**
     * Order book reset
     */
    ORDER_BOOK_RESET((short) 109),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final TradSesEvent[] BY_WIRE = new TradSesEvent[256];

    static {
        for (TradSesEvent value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradSesEvent(short wire) {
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
    public static TradSesEvent get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
