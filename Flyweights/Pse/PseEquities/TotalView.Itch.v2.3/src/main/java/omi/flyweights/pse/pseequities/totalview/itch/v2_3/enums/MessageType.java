package omi.flyweights.pse.pseequities.totalview.itch.v2_3.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Time Stamp - Seconds Message.
     */
    TIME_STAMP_SECONDS_MESSAGE('T'),

    /**
     * System Event Message.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Trading Schedule Message.
     */
    TRADING_SCHEDULE_MESSAGE('s'),

    /**
     * Tick Size Table.
     */
    PRICE_TICK_SIZE_MESSAGE('L'),

    /**
     * Tick Size Table.
     */
    QUANTITY_TICK_SIZE_MESSAGE('M'),

    /**
     * Orderbook Directory Message.
     */
    ORDERBOOK_DIRECTORY_MESSAGE('R'),

    /**
     * Orderbook Restrictions Message.
     */
    ORDERBOOK_RESTRICTIONS_MESSAGE('k'),

    /**
     * Stock Trading Action Message.
     */
    ORDERBOOK_TRADING_ACTION_MESSAGE('H'),

    /**
     * Add Order Message.
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * Order Executed Message.
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * Order Executed (with Broker ID) Message.
     */
    ORDER_EXECUTED_WITH_BROKER_ID_MESSAGE('e'),

    /**
     * Order Executed with Price Message.
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * Order Executed with Price (and Broker ID) Message.
     */
    ORDER_EXECUTED_WITH_PRICE_AND_BROKER_ID_MESSAGE('c'),

    /**
     * Broken Trade Message.
     */
    BROKEN_TRADE_MESSAGE('B'),

    /**
     * Order Delete Message.
     */
    ORDER_DELETE_MESSAGE('D'),

    /**
     * Order Replace Message.
     */
    ORDER_REPLACE_MESSAGE('U'),

    /**
     * Indicative Price/Quantity Message.
     */
    INDICATIVE_PRICE_QUANTITY_MESSAGE('I'),

    /**
     * Trade Message.
     */
    TRADE_MESSAGE('P'),

    /**
     * Trade (with Broker ID) Message.
     */
    TRADE_WITH_BROKER_ID_MESSAGE('p'),

    /**
     * Foreign Shares Available Message.
     */
    FOREIGN_SHARES_AVAILABLE_MESSAGE('f');

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageType(char wire) {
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
    public static MessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
