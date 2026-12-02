package omi.flyweights.nyse.nyseequities.openbook.ultra.v2_1_b.enums;

/**
 * This field identifies the type of message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * This message is sent to reset the Packet Sequence Number.
     */
    SEQUENCE_NUMBER_RESET_MESSAGE(1),

    /**
     * Ultra heartbeat message.
     */
    HEARTBEAT_MESSAGE(2),

    /**
     * This message will be sent over the Retransmission multicast channels to inform the clients of unavailability of a range of messages for which they have requested a retransmission.
     */
    UNAVAILABLE_MESSAGE(5),

    /**
     * This message will be sent immediately via TCP/IP in response to the client's request for a retransmission, refresh, or Symbol Index information. The requested information will follow in the appropriate retransmission or refresh channel.
     */
    REQUEST_RESPONSE_MESSAGE(10),

    /**
     * Heartbeat Subscription message.
     */
    HEARTBEAT_SUBSCRIPTION_MESSAGE(19),

    /**
     * This message is sent by clients to request a retransmission of missed packets. In response, a Request Response message (type 10) will be sent back over the Request TCP connection, and the retransmitted packets will be delivered over the Retransmission channels.
     */
    RETRANSMISSION_REQUEST_MESSAGE(20),

    /**
     * This message is sent by clients requesting a full book refresh.
     */
    BOOK_REFRESH_REQUEST_MESSAGE(22),

    /**
     * Clients that remain connected to the Request server intraday must respond within 120 seconds to any heartbeat received with a single message of this type in its own packet. This response demonstrates that the TCP connection is still alive and prevents the Request Server from closing the connection.
     */
    HEARTBEAT_RESPONSE_MESSAGE(24),

    /**
     * The Extended Book Refresh Request message allows the client to request a refresh by symbol index as opposed to symbol, and to request a refresh of all symbols in a channel.
     */
    EXTENDED_BOOK_REFRESH_REQUEST_MESSAGE(27),

    /**
     * This message is sent by clients requesting a refresh of Symbol Index mapping information only.
     */
    SYMBOL_INDEX_MAPPING_REQUEST_MESSAGE(34),

    /**
     * This message is sent by the NYSE in response to a Symbol Index Request. When requesting Symbol Index Mapping, the request must be sent to the symbol's corresponding channel, otherwise it will not be honored.
     */
    SYMBOL_INDEX_MAPPING_RESPONSE_MESSAGE(35),

    /**
     * This message contains the complete order book for a single symbol, with all price points, an aggregated quantity at each price point and symbol mapping information.
     */
    FULL_UPDATE_MESSAGE(230),

    /**
     * A Delta Update message is published in response to events that occur in the book such as interest being added, executions, cancellations and interest routed to a different market.
     */
    DELTA_UPDATE_MESSAGE(231);

    private static final MessageType[] VALUES = values();

    private final int wire;

    MessageType(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(int wire) {
        for (MessageType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
