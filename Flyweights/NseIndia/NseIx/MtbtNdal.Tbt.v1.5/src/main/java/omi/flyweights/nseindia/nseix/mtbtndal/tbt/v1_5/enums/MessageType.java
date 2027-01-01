package omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.enums;

/**
 * cMsgType. Code identifying message type [1, Char]
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Beginning of day contract master information, sent before the market opens on Stream Id no. 99, for contracts valid in the NSE IX market.
     */
    CONTRACT_INFORMATION_MESSAGE('c'),

    /**
     * Information about the spread contracts valid in the NSE IX market, sent on Stream Id no. 99.
     */
    SPREAD_CONTRACT_INFORMATION_MESSAGE('d'),

    /**
     * For every new order request, this message is sent. All new order requests are sent, including the active orders.
     */
    NEW_ORDER_MESSAGE('N'),

    /**
     * For every order modification request, this message is sent. Modifications must be handled on the basis of Order Id and not on Price; one whose original Order Id is not found should be treated as a New Order.
     */
    ORDER_MODIFICATION_MESSAGE('M'),

    /**
     * For every order cancellation request, this message is sent. Cancellations must be handled on the basis of Order Id and not on Price; one whose original Order Id is not found should be ignored.
     */
    ORDER_CANCELLATION_MESSAGE('X'),

    /**
     * Sent whenever an order in the order book gets executed fully or partially. Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored; both are never zero at the same time.
     */
    TRADE_MESSAGE('T'),

    /**
     * For every new spread order request, this message is sent. All new spread order requests are sent, including the active orders.
     */
    NEW_SPREAD_ORDER_MESSAGE('G'),

    /**
     * For every spread order modification request, this message is sent.
     */
    SPREAD_ORDER_MODIFICATION_MESSAGE('H'),

    /**
     * For every spread order cancellation request, this message is sent.
     */
    SPREAD_ORDER_CANCELLATION_MESSAGE('J'),

    /**
     * Sent whenever a spread order in the order book gets executed fully or partially. Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored.
     */
    SPREAD_TRADE_MESSAGE('K'),

    /**
     * Sent whenever the status of the market is changed to pre-open, pre-open end, open, closed, pre-close or pre-close end, for both T and T+1 sessions.
     */
    MARKET_STATUS_MESSAGE('S'),

    /**
     * Indicative equilibrium price and quantity, sent for contracts with pre-open and pre-close sessions, only between the pre-open or pre-close and the pre-open end or pre-close end statuses, when the indicative price and quantity are determined or updated during order collection.
     */
    INDICATIVE_PRICE_AND_QUANTITY_MESSAGE('P'),

    /**
     * End of session market statistics (Bhavcopy), sent on Stream Id no. 99.
     */
    MARKET_STATISTICS_INFORMATION_MESSAGE('f'),

    /**
     * Open interest of the contracts traded, sent during trading hours on Stream Id no. 99.
     */
    OPEN_INTEREST_MESSAGE('o'),

    /**
     * Sent when there is no data available for a few seconds. The sequence number field in the Stream Header will have the value 0 (zero) for this message.
     */
    HEARTBEAT_MESSAGE('Z');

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
