package omi.flyweights.nseindia.nsecom.recovery.tbt.v7_1.enums;

/**
 * cMsgType. Code identifying message type [1, Char]
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * For every new order request, this message is sent.
     */
    NEW_ORDER_MESSAGE('N'),

    /**
     * For every order modification request, this message is sent.
     */
    ORDER_MODIFICATION_MESSAGE('M'),

    /**
     * For every order cancellation request, this message is sent.
     */
    ORDER_CANCELLATION_MESSAGE('X'),

    /**
     * This message is sent whenever an order in the order book gets executed fully or partially.
     */
    TRADE_MESSAGE('T'),

    /**
     * FO and CD segments only. For every new spread order request, this message is sent.
     */
    NEW_SPREAD_ORDER_MESSAGE('G'),

    /**
     * FO and CD segments only. For every spread order modification request, this message is sent.
     */
    SPREAD_ORDER_MODIFICATION_MESSAGE('H'),

    /**
     * FO and CD segments only. For every spread order cancellation request, this message is sent.
     */
    SPREAD_ORDER_CANCELLATION_MESSAGE('J'),

    /**
     * FO and CD segments only. This message is sent whenever a spread order in the order book gets executed fully or partially.
     */
    SPREAD_TRADE_MESSAGE('K'),

    /**
     * For CM and FO segments only. This message is sent whenever a Trade gets cancelled.
     */
    TRADE_CANCEL_MESSAGE('C'),

    /**
     * Heartbeat message will be sent when there is no data available for a few seconds. Only applicable for UDP TBT multicast channels.
     */
    HEARTBEAT_MESSAGE('Z'),

    /**
     * First message sent by the Recovery Server, indicating whether the request was processed successfully.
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
