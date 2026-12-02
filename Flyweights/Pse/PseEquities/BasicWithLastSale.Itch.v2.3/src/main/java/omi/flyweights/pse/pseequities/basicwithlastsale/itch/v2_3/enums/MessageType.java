package omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.enums;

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
     * Trade Message.
     */
    TRADE_MESSAGE('P'),

    /**
     * Trade (with Broker ID) Message.
     */
    TRADE_WITH_BROKER_ID_MESSAGE('p'),

    /**
     * BBO Quotation Message.
     */
    BBO_QUOTATION_MESSAGE('O');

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
