package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * tradingStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingStatus {

    /**
     * TradingHalt
     */
    TRADING_HALT((short) 2),

    /**
     * Close
     */
    CLOSE((short) 4),

    /**
     * NewPriceIndication
     */
    NEW_PRICE_INDICATION((short) 15),

    /**
     * ReadyToTrade
     */
    READY_TO_TRADE((short) 17),

    /**
     * NotAvailableForTrading
     */
    NOT_AVAILABLE_FOR_TRADING((short) 18),

    /**
     * UnknownOrInvalid
     */
    UNKNOWN_OR_INVALID((short) 20),

    /**
     * PreOpen
     */
    PRE_OPEN((short) 21),

    /**
     * PreCross
     */
    PRE_CROSS((short) 24),

    /**
     * Cross
     */
    CROSS((short) 25),

    /**
     * PostClose
     */
    POST_CLOSE((short) 26),

    /**
     * NoChange
     */
    NO_CHANGE((short) 103),

    /**
     * AcceptingOrders
     */
    ACCEPTING_ORDERS((short) 65),

    /**
     * TradingHalted
     */
    TRADING_HALTED((short) 72),

    /**
     * OrderAcceptancePeriod
     */
    ORDER_ACCEPTANCE_PERIOD((short) 79),

    /**
     * TradingPaused
     */
    TRADING_PAUSED((short) 80),

    /**
     * QuoteOnly
     */
    QUOTE_ONLY((short) 81),

    /**
     * PreOpening
     */
    PRE_OPENING((short) 82),

    /**
     * ExchangeSpecificSuspension
     */
    EXCHANGE_SPECIFIC_SUSPENSION((short) 83),

    /**
     * Trading
     */
    TRADING((short) 84),

    /**
     * Closed
     */
    CLOSED((short) 88),

    /**
     * Not set: no source has given a value.
     */
    UNSET((short) 255);

    private static final TradingStatus[] BY_WIRE = new TradingStatus[256];

    static {
        for (TradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingStatus(short wire) {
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
    public static TradingStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
