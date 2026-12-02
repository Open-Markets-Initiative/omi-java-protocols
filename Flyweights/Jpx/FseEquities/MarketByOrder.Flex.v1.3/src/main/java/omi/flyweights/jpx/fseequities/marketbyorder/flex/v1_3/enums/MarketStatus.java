package omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.enums;

/**
 * Indicates market status
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketStatus {

    /**
     * Morning Session Order Acceptance Time
     */
    MORNING_SESSION_ORDER_ACCEPTANCE_TIME((short) 11),

    /**
     * Morning Session Trading Hours
     */
    MORNING_SESSION_TRADING_HOURS((short) 12),

    /**
     * End Of Morning Session
     */
    END_OF_MORNING_SESSION((short) 19),

    /**
     * Afternoon Session Order Acceptance Time
     */
    AFTERNOON_SESSION_ORDER_ACCEPTANCE_TIME((short) 21),

    /**
     * Afternoon Session Trading Hours
     */
    AFTERNOON_SESSION_TRADING_HOURS((short) 22),

    /**
     * Afternoon Session Pre Closing
     */
    AFTERNOON_SESSION_PRE_CLOSING((short) 23),

    /**
     * End Of Afternoon Session
     */
    END_OF_AFTERNOON_SESSION((short) 29);

    private static final MarketStatus[] BY_WIRE = new MarketStatus[256];

    static {
        for (MarketStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MarketStatus(short wire) {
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
    public static MarketStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
