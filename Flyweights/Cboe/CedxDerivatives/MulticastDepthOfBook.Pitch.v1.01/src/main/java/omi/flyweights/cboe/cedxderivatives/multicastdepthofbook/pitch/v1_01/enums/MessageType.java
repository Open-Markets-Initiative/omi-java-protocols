package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_01.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Time
     */
    TIME_MESSAGE((short) 32),

    /**
     * Unit Clear
     */
    UNIT_CLEAR_MESSAGE((short) 151),

    /**
     * Add Order — Long
     */
    ADD_ORDER_LONG_MESSAGE((short) 64),

    /**
     * Add Order — Short
     */
    ADD_ORDER_SHORT_MESSAGE((short) 34),

    /**
     * Order Executed
     */
    ORDER_EXECUTED_MESSAGE((short) 35),

    /**
     * Order Executed at Price/Size
     */
    ORDER_EXECUTED_AT_PRICE_SIZE_MESSAGE((short) 36),

    /**
     * Reduce Size — Long
     */
    REDUCE_SIZE_LONG_MESSAGE((short) 37),

    /**
     * Reduce Size — Short
     */
    REDUCE_SIZE_SHORT_MESSAGE((short) 38),

    /**
     * Modify Order — Long
     */
    MODIFY_ORDER_LONG_MESSAGE((short) 39),

    /**
     * Modify Order — Short
     */
    MODIFY_ORDER_SHORT_MESSAGE((short) 40),

    /**
     * Delete Order
     */
    DELETE_ORDER_MESSAGE((short) 41),

    /**
     * Trade — Long
     */
    TRADE_LONG_MESSAGE((short) 65),

    /**
     * Trade — Short
     */
    TRADE_SHORT_MESSAGE((short) 43),

    /**
     * Trade — Extended
     */
    TRADE_EXTENDED_MESSAGE((short) 50),

    /**
     * End of Session
     */
    END_OF_SESSION_MESSAGE((short) 45),

    /**
     * Transaction Begin
     */
    TRANSACTION_BEGIN_MESSAGE((short) 188),

    /**
     * Transaction End
     */
    TRANSACTION_END_MESSAGE((short) 189),

    /**
     * Trading Status
     */
    TRADING_STATUS_MESSAGE((short) 49),

    /**
     * Auction Summary Message
     */
    AUCTION_SUMMARY_MESSAGE((short) 150),

    /**
     * Opening Auction Update Message
     */
    OPENING_AUCTION_UPDATE_MESSAGE((short) 209),

    /**
     * Auction Notification Message
     */
    AUCTION_NOTIFICATION_MESSAGE((short) 173),

    /**
     * Auction Cancel Message
     */
    AUCTION_CANCEL_MESSAGE((short) 174),

    /**
     * Auction Trade Message
     */
    AUCTION_TRADE_MESSAGE((short) 223),

    /**
     * Auction Liquidity Message
     */
    AUCTION_LIQUIDITY_MESSAGE((short) 222),

    /**
     * Width Update Message
     */
    WIDTH_UPDATE_MESSAGE((short) 210),

    /**
     * Futures Instrument Definition Message
     */
    FUTURES_INSTRUMENT_DEFINITION_MESSAGE((short) 218),

    /**
     * Options Instrument Definition Message
     */
    OPTIONS_INSTRUMENT_DEFINITION_MESSAGE((short) 219),

    /**
     * Complex Instrument Definition Message
     */
    COMPLEX_INSTRUMENT_DEFINITION_MESSAGE((short) 220),

    /**
     * Trade Break Message
     */
    TRADE_BREAK_MESSAGE((short) 44),

    /**
     * Settlement Message
     */
    SETTLEMENT_MESSAGE((short) 185),

    /**
     * End of Day Message
     */
    END_OF_DAY_MESSAGE((short) 186);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageType(short wire) {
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
    public static MessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
