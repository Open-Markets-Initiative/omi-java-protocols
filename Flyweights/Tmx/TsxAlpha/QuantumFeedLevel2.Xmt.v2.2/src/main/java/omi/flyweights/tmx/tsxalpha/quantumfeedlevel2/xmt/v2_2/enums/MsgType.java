package omi.flyweights.tmx.tsxalpha.quantumfeedlevel2.xmt.v2_2.enums;

/**
 * Msg Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MsgType {

    /**
     * The Heartbeat message is sent by either side during idle periods for the opposite side to detect whether the session is still alive.
     */
    HEARTBEAT('0'),

    /**
     * Symbol Status messages contain information regarding equity, debenture, or trading Instruments for the current trading day for Alpha and Alpha X/ DRK. One message is disseminated for each valid symbol at the beginning of each trading day.
     */
    SYMBOL_STATUS_MESSAGE('J'),

    /**
     * An Order Book message provides public information for all open non-terms orders in the market at the start of day. One message is disseminated for each valid non-terms order at the beginning of each trading day. Feed clients can use the Order Book message to initialize their order book for the current trading day.
     */
    ORDER_BOOK_MESSAGE('G'),

    /**
     * A Market State Update message is disseminated each time a notice of a market state change or a trading session change is sent from the Trading Engine
     */
    MARKET_STATE_UPDATE_MESSAGE('E'),

    /**
     * An Order Booked message is disseminated in response to a new non-terms order being entered into the trading system
     */
    ORDER_BOOKED_MESSAGE('P'),

    /**
     * An Order Cancelled message is disseminated if a non-terms order is cancelled
     */
    ORDER_CANCELLED_MESSAGE('Q'),

    /**
     * An Order Price-Time Assigned message is disseminated when a new Price or Time is assigned to a non-terms order
     */
    ORDER_PRICE_TIME_ASSIGNED_MESSAGE('R'),

    /**
     * A Stock Status notification is disseminated in response to a change in stock status from the Trading Engine
     */
    STOCK_STATUS_MESSAGE('I'),

    /**
     * A Trade Report is generated when a trade occurs that has no settlement terms.
     */
    TRADE_REPORT_MESSAGE('S'),

    /**
     * A Trade Report – Terms is generated when a trade occurs that has settlement terms.
     */
    TRADE_REPORT_TERMS_MESSAGE('p'),

    /**
     * A Trade Cancelled message is generated when a trade with no settlement terms is cancelled.
     */
    TRADE_CANCELLED_MESSAGE('T'),

    /**
     * A Trade Cancelled – Terms message is generated when a trade with settlement terms is cancelled.
     */
    TRADE_CANCELLED_TERMS_MESSAGE('q'),

    /**
     * A Trade Correction message is generated when a trade with no settlement terms is corrected
     */
    TRADE_CORRECTION_MESSAGE('U'),

    /**
     * A Trade Correction – Terms message is generated when a trade with settlement terms is corrected.
     */
    TRADE_CORRECTION_TERMS_MESSAGE('r');

    private static final MsgType[] BY_WIRE = new MsgType[256];

    static {
        for (MsgType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MsgType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MsgType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
