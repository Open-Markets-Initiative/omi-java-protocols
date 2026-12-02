package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * securityTradingStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityTradingStatus {

    /**
     * TradingHalt_Suspended
     */
    TRADING_HALT_SUSPENDED((short) 2),

    /**
     * NoOpen_NoResume_PreClose
     */
    NO_OPEN_NO_RESUME_PRE_CLOSE((short) 4),

    /**
     * ReadyToTrade_Open
     */
    READY_TO_TRADE_OPEN((short) 17),

    /**
     * NotAvailableForTrading_Close
     */
    NOT_AVAILABLE_FOR_TRADING_CLOSE((short) 18),

    /**
     * NotTraded
     */
    NOT_TRADED((short) 19),

    /**
     * UnknownOrInvalid_Expired
     */
    UNKNOWN_OR_INVALID_EXPIRED((short) 20),

    /**
     * PreOpen
     */
    PRE_OPEN((short) 21),

    /**
     * TradingAsStrategyLegOnly_Open
     */
    TRADING_AS_STRATEGY_LEG_ONLY_OPEN((short) 100);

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
