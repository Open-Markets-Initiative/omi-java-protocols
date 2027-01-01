package omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.enums;

/**
 * cMsgType. Code identifying message type [1, Char]
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Sent for every new order request, including the active orders (section 6.1).
     */
    NEW_ORDER_MESSAGE('N'),

    /**
     * Sent for every order modification request (section 6.1). When the original Order Id is not found, the message is treated as a new order.
     */
    ORDER_MODIFICATION_MESSAGE('M'),

    /**
     * Sent for every order cancellation request (section 6.1). When the original Order Id is not found, the message is ignored.
     */
    ORDER_CANCELLATION_MESSAGE('X'),

    /**
     * Sent whenever an order in the order book gets executed fully or partially (section 6.2). Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored; both are never zero at the same time.
     */
    TRADE_MESSAGE('T'),

    /**
     * Sent for every new spread order request, including the active orders (section 6.3).
     */
    NEW_SPREAD_ORDER_MESSAGE('G'),

    /**
     * Sent for every spread order modification request (section 6.3).
     */
    SPREAD_ORDER_MODIFICATION_MESSAGE('H'),

    /**
     * Sent for every spread order cancellation request (section 6.3).
     */
    SPREAD_ORDER_CANCELLATION_MESSAGE('J'),

    /**
     * Sent whenever a spread order in the order book gets executed fully or partially (section 6.4). Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored.
     */
    SPREAD_TRADE_MESSAGE('K'),

    /**
     * Sent whenever the status of the market is changed to preopen, preopen-end, open, closed, preclose and preclose-end, for both T and T+1 sessions (section 6.5).
     */
    MARKET_STATUS_MESSAGE('S'),

    /**
     * Indicative equilibrium price and quantity, sent for contracts with pre-open and pre-close sessions, only between the preopen or preclose and the preopen end or preclose end statuses, when the indicative price and quantity are determined or updated during order collection (section 6.6).
     */
    INDICATIVE_PRICE_AND_QUANTITY_MESSAGE('P'),

    /**
     * Sent when there is no data available for a few seconds; the sequence number field in the Stream Header will have the value 0 (zero) (section 9).
     */
    HEARTBEAT_MESSAGE('Z'),

    /**
     * First message sent by the Recovery Server, indicating whether the request was processed successfully; the Stream Header's sequence number is zero.
     */
    TICK_DATA_RECOVERY_RESPONSE_MESSAGE('Y');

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
