package omi.nyse.arcaequities.arcabook.xdp.v1_9_a.enums;

import java.util.Optional;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * This message is sent to ‘reset’ the Packet Sequence Number at start of day, in response to failures, and so forth. Note that this message will contain a valid sequence number.
     */
    SEQUENCE_NUMBER_RESET_MESSAGE(1, "This message is sent to \u2018reset\u2019 the Packet Sequence Number at start of day, in response to failures, and so forth. Note that this message will contain a valid sequence number."),

    /**
     * Time Reference messages are sent only in the production multicast streams and represent the whole number of seconds in UTC time from the Matching Engines. These messages are sent out when required, not during specific time intervals.
     */
    SOURCE_TIME_REFERENCE_MESSAGE(2, "Time Reference messages are sent only in the production multicast streams and represent the whole number of seconds in UTC time from the Matching Engines. These messages are sent out when required, not during specific time intervals."),

    /**
     * Clients that choose to establish and remain connected to the Retransmission Server intraday must respond to a heartbeat message with a heartbeat response message.
     */
    HEARTBEAT_RESPONSE_MESSAGE(12, "Clients that choose to establish and remain connected to the Retransmission Server intraday must respond to a heartbeat message with a heartbeat response message."),

    /**
     * This message is sent by clients requesting missing messages identified by a sequence number gap. Upon receipt of a valid retransmission request message, the requested message(s) will be sent. The requested message(s) have the same message format and content as the original sent by the system.
     */
    RETRANSMISSION_REQUEST_MESSAGE(10, "This message is sent by clients requesting missing messages identified by a sequence number gap. Upon receipt of a valid retransmission request message, the requested message(s) will be sent. The requested message(s) have the same message format and content as the original sent by the system."),

    /**
     * This message is sent by clients requesting a refresh. The system will provide the appropriate message(s) in response.
     */
    REFRESH_REQUEST_MESSAGE(15, "This message is sent by clients requesting a refresh. The system will provide the appropriate message(s) in response."),

    /**
     * This message will be sent immediately via TCP/IP in response to the client’s request for retransmission, refresh or symbol mapping messages.
     */
    REQUEST_RESPONSE_MESSAGE(11, "This message will be sent immediately via TCP/IP in response to the client\u2019s request for retransmission, refresh or symbol mapping messages."),

    /**
     * This message is sent by Subscribers via TCP/IP requesting the Symbol index mapping
     */
    SYMBOL_INDEX_MAPPING_REQUEST_MESSAGE(13, "This message is sent by Subscribers via TCP/IP requesting the Symbol index mapping"),

    /**
     * This message is sent to Subscribers via TCP/IP or Multicast upon request of the Symbol index mapping. A Binary zero in any field (including ASCII) unless specified represents that the information is not currently available.
     */
    SYMBOL_INDEX_MAPPING_MESSAGE(3, "This message is sent to Subscribers via TCP/IP or Multicast upon request of the Symbol index mapping. A Binary zero in any field (including ASCII) unless specified represents that the information is not currently available."),

    /**
     * This message will be sent to inform the subscribers of other vendor symbology that maps to NYSE Symbols
     */
    VENDOR_MAPPING_MESSAGE(4, "This message will be sent to inform the subscribers of other vendor symbology that maps to NYSE Symbols"),

    /**
     * This message will be sent to inform the subscribers of unavailability of a range of messages for which they may have requested retransmission via the Retransmission Multicast channels.
     */
    MESSAGE_UNAVAILABLE_MESSAGE(31, "This message will be sent to inform the subscribers of unavailability of a range of messages for which they may have requested retransmission via the Retransmission Multicast channels."),

    /**
     * The following table describes the body fields of a Symbol Clear message. This message is sent by NYSE Euronext in response to issues with a specific symbol, i.e. system problems that corrupt order book, a local failover, or DR situation.
     */
    SYMBOL_CLEAR_MESSAGE(32, "The following table describes the body fields of a Symbol Clear message. This message is sent by NYSE Euronext in response to issues with a specific symbol, i.e. system problems that corrupt order book, a local failover, or DR situation."),

    /**
     * This message is sent in response to a trading session change for a specific symbol. All open order that is not in the same Trading Session should be deleted for that symbol.
     */
    TRADING_SESSION_CHANGE_MESSAGE(33, "This message is sent in response to a trading session change for a specific symbol. All open order that is not in the same Trading Session should be deleted for that symbol."),

    /**
     * This message will be sent to inform the subscribers of Trading Halts on the securities traded.
     */
    SECURITY_STATUS_MESSAGE(34, "This message will be sent to inform the subscribers of Trading Halts on the securities traded."),

    /**
     * This message is the first message type sent each refresh packet and will never been sent out as its own packet.
     */
    REFRESH_HEADER_MESSAGE(35, "This message is the first message type sent each refresh packet and will never been sent out as its own packet."),

    /**
     * Order Book Add Order message. Size of the message: 31 bytes (NYSE, NYSE MKT and NYSE Arca).
     */
    ADD_ORDER_MESSAGE(100, "Order Book Add Order message. Size of the message: 31 bytes (NYSE, NYSE MKT and NYSE Arca)."),

    /**
     * Order Book Attribution Add Order message. Size of the message: NYSE 31 bytes, NYSE MKT 31 bytes, NYSE Arca 36 bytes.
     */
    ATTRIBUTED_ADD_ORDER_MESSAGE(107, "Order Book Attribution Add Order message. Size of the message: NYSE 31 bytes, NYSE MKT 31 bytes, NYSE Arca 36 bytes."),

    /**
     * Sent when an order in the Order Book is modified: the price or the size of the order changes, or the order is routed to an away market with some shares remaining in the Order Book. The Order ID refers to the original order sent in the add order message. Size of the message: 31 bytes (NYSE, NYSE MKT and NYSE Arca).
     */
    MODIFY_ORDER_MESSAGE(101, "Sent when an order in the Order Book is modified: the price or the size of the order changes, or the order is routed to an away market with some shares remaining in the Order Book. The Order ID refers to the original order sent in the add order message. Size of the message: 31 bytes (NYSE, NYSE MKT and NYSE Arca)."),

    /**
     * Sent when an order is taken off of the order book: the order is cancelled, expires, or is routed to an away market. Size of the message: 23 bytes (NYSE, NYSE MKT and NYSE Arca).
     */
    DELETE_ORDER_MESSAGE(102, "Sent when an order is taken off of the order book: the order is cancelled, expires, or is routed to an away market. Size of the message: 23 bytes (NYSE, NYSE MKT and NYSE Arca)."),

    /**
     * Order Book Execution message. With reason codes set to zero, a partial fill is followed by a modify message and a full fill by a delete message for the executed OrderID; with reason codes in use, only the execution message is sent, with reason code 7 (reduce the order's volume) or 3 (remove the order). Size of the message: 34 bytes (NYSE, NYSE MKT and NYSE Arca).
     */
    EXECUTION_MESSAGE(103, "Order Book Execution message. With reason codes set to zero, a partial fill is followed by a modify message and a full fill by a delete message for the executed OrderID; with reason codes in use, only the execution message is sent, with reason code 7 (reduce the order's volume) or 3 (remove the order). Size of the message: 34 bytes (NYSE, NYSE MKT and NYSE Arca)."),

    /**
     * Sent only during a refresh or after a symbol clear which will result in a book refresh. Size of the message: 35 bytes (NYSE, NYSE MKT and NYSE Arca).
     */
    ADD_ORDER_REFRESH_MESSAGE(106, "Sent only during a refresh or after a symbol clear which will result in a book refresh. Size of the message: 35 bytes (NYSE, NYSE MKT and NYSE Arca)."),

    /**
     * Sent by NYSE Arca only during a refresh or after a symbol clear which will result in a book refresh. Size of the message: NYSE 35 bytes, NYSE MKT 35 bytes, NYSE Arca 40 bytes.
     */
    ATTRIBUTED_ADD_ORDER_REFRESH_MESSAGE(108, "Sent by NYSE Arca only during a refresh or after a symbol clear which will result in a book refresh. Size of the message: NYSE 35 bytes, NYSE MKT 35 bytes, NYSE Arca 40 bytes."),

    /**
     * Imbalance message. Size of the message: 52 bytes (NYSE, NYSE MKT and NYSE Arca).
     */
    IMBALANCE_MESSAGE(105, "Imbalance message. Size of the message: 52 bytes (NYSE, NYSE MKT and NYSE Arca).");

    private final int wire;

    private final String description;

    MessageType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<MessageType> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(SEQUENCE_NUMBER_RESET_MESSAGE);
            case 2 -> Optional.of(SOURCE_TIME_REFERENCE_MESSAGE);
            case 12 -> Optional.of(HEARTBEAT_RESPONSE_MESSAGE);
            case 10 -> Optional.of(RETRANSMISSION_REQUEST_MESSAGE);
            case 15 -> Optional.of(REFRESH_REQUEST_MESSAGE);
            case 11 -> Optional.of(REQUEST_RESPONSE_MESSAGE);
            case 13 -> Optional.of(SYMBOL_INDEX_MAPPING_REQUEST_MESSAGE);
            case 3 -> Optional.of(SYMBOL_INDEX_MAPPING_MESSAGE);
            case 4 -> Optional.of(VENDOR_MAPPING_MESSAGE);
            case 31 -> Optional.of(MESSAGE_UNAVAILABLE_MESSAGE);
            case 32 -> Optional.of(SYMBOL_CLEAR_MESSAGE);
            case 33 -> Optional.of(TRADING_SESSION_CHANGE_MESSAGE);
            case 34 -> Optional.of(SECURITY_STATUS_MESSAGE);
            case 35 -> Optional.of(REFRESH_HEADER_MESSAGE);
            case 100 -> Optional.of(ADD_ORDER_MESSAGE);
            case 107 -> Optional.of(ATTRIBUTED_ADD_ORDER_MESSAGE);
            case 101 -> Optional.of(MODIFY_ORDER_MESSAGE);
            case 102 -> Optional.of(DELETE_ORDER_MESSAGE);
            case 103 -> Optional.of(EXECUTION_MESSAGE);
            case 106 -> Optional.of(ADD_ORDER_REFRESH_MESSAGE);
            case 108 -> Optional.of(ATTRIBUTED_ADD_ORDER_REFRESH_MESSAGE);
            case 105 -> Optional.of(IMBALANCE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
