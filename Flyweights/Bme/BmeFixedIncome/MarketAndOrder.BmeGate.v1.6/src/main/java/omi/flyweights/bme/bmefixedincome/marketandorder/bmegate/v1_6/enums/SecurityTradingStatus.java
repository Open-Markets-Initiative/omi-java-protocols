package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Security Trading Status
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityTradingStatus {

    /**
     * Ready To Trade
     */
    READY_TO_TRADE((short) 17),

    /**
     * Not Available For Trading
     */
    NOT_AVAILABLE_FOR_TRADING((short) 18),

    /**
     * Not Traded On This Segment
     */
    NOT_TRADED_ON_THIS_SEGMENT((short) 19),

    /**
     * Unknown Or Invalid
     */
    UNKNOWN_OR_INVALID((short) 20),

    /**
     * Pre Open
     */
    PRE_OPEN((short) 21),

    /**
     * Post Close Ready To Trade In Tal
     */
    POST_CLOSE_READY_TO_TRADE_IN_TAL((short) 26),

    /**
     * Fast Market
     */
    FAST_MARKET((short) 23),

    /**
     * Extraordinary Market Conditions
     */
    EXTRAORDINARY_MARKET_CONDITIONS((short) 100);

    private static final SecurityTradingStatus[] BY_WIRE = new SecurityTradingStatus[256];

    static {
        for (SecurityTradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityTradingStatus(short wire) {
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
    public static SecurityTradingStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
