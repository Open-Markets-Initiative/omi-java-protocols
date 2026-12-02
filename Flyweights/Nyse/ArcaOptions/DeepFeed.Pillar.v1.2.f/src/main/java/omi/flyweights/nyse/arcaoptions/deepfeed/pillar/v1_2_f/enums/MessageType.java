package omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.enums;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * This message is sent to reset the Message Sequence Number at start of day, or in response to failures.
     */
    SEQUENCE_NUMBER_RESET_MESSAGE(1),

    /**
     * This message is sent at the start of every second during periods of active data publication
     */
    TIME_REFERENCE_MESSAGE(2),

    /**
     * This message is published over the real-time data channels at system startup or in the context of a refresh sequence after a Matching Engine or XDP Publisher failover. It provides referential data for a single specified symbol.
     */
    SYMBOL_INDEX_MAPPING_MESSAGE(3),

    /**
     * Clients who have experienced a sequence number gap and need a retransmission of the missed messages should send a Retransmission Request message via TCP to the Request Controller. A Request Response message will be sent over the TCP connection back to the client, and if the request was valid, the requested message(s) will be re-published over the relevant Retransmission multicast channel.
     */
    RETRANSMISSION_REQUEST_MESSAGE(10),

    /**
     * This message will be sent immediately via TCP/IP in response to the client’s request for retransmission, refresh or Symbol Mapping messages.
     */
    REQUEST_RESPONSE_MESSAGE(11),

    /**
     * Clients who remain connected to the Retransmission Server intraday must respond to a Heartbeat with a Heartbeat Response message within 5 seconds. If no timely client response is received, the connection will be closed.
     */
    HEARTBEAT_RESPONSE_MESSAGE(12),

    /**
     * This message is sent by clients via TCP/IP requesting the Symbol Index Mapping messages for one or all symbols in a specified channel.
     */
    SYMBOL_INDEX_MAPPING_REQUEST_MESSAGE(13),

    /**
     * Clients who have experienced a failure and need a refresh of the state of one or all symbols in a specific channel should send a Retransmission Request message via TCP to the Request Controller. A Request Response message will be sent over the TCP connection back to the client, and if the request was valid, the requested message(s) will be published over the relevant Refresh multicast channel.
     */
    REFRESH_REQUEST_MESSAGE(15),

    /**
     * This message will be sent over the Retransmission multicast channels to inform clients of unavailability of a range of messages (or part of a range) for which they may have requested a retransmission.
     */
    MESSAGE_UNAVAILABLE_MESSAGE(31),

    /**
     * In case of a failure and recovery of a Matching Engine or an XDP Publisher, the publisher may send a full state refresh for every symbol affected. This kind of unrequested refresh is preceded by a Symbol Clear message. The client should react to receipt of a Symbol Clear message by clearing all state information for the specified symbol in anticipation of receiving a full state refresh.
     */
    SYMBOL_CLEAR_MESSAGE(32),

    /**
     * This message informs clients of changes in the status of a specific security, such as Trading Halts, Short Sale Restriction state changes, etc.
     */
    SECURITY_STATUS_MESSAGE(34),

    /**
     * The first message in each packet of refresh messages published over the Refresh multicast channels is of this type.
     */
    REFRESH_HEADER_MESSAGE(35),

    /**
     * This message is published over the real-time data channels at system startup or in the context of a refresh sequence after a Matching Engine or PILLAR Publisher failover.
     */
    OUTRIGHT_SERIES_INDEX_MAPPING(50),

    /**
     * This message informs clients of changes in the status of a specific option outright series and complex series
     */
    OPTIONS_STATUS_MESSAGE(51),

    /**
     * An Options Add Order message is published when a new visible order has been received and added to the book.
     */
    OPTIONS_ADD_ORDER_MESSAGE(300),

    /**
     * An Options Modify Order message is sent when the price or volume of an order is changed due to an event other than a cancel-replace, or full or partial execution.
     */
    OPTIONS_MODIFY_ORDER_MESSAGE(301),

    /**
     * An Options Modify Order message is sent when the price or volume of an order is changed due to an event other than a cancel-replace, or full or partial execution.
     */
    OPTIONS_DELETE_ORDER_MESSAGE(302),

    /**
     * An Options Order Execution message is sent when an order is partially or fully executed.
     */
    OPTIONS_ORDER_EXECUTION_MESSAGE(303),

    /**
     * An Options Replace Order message is published when a cancel/replace order is received.
     */
    OPTIONS_REPLACE_ORDER_MESSAGE(304),

    /**
     * Options Imbalance messages are published once a second during opening and re-opening auctions to update price and volume information.
     */
    OPTIONS_IMBALANCE_MESSAGE(305),

    /**
     * See the Pillar Common Client Specification for details on Time Reference and Symbol/Series Index Mapping messages, and Order ID and Price field formats.
     */
    OPTIONS_ADD_ORDER_REFRESH_MESSAGE(306),

    /**
     * The Request for outright series RFQ data is published for outright series.
     */
    OPTIONS_SERIES_RFQ_MESSAGE(307),

    /**
     * An Options Non Displayed Trade message is published as a result of a match between two non-displayed orders.
     */
    OPTIONS_NON_DISPLAYED_TRADE_MESSAGE(310),

    /**
     * An Options Cross Trade message is published on completion of a crossing from the opening and re-opening auction, and shows the bulk volume that traded in the auction. The Cross Type field indicates the auction type. Additionally, a non-printable Order Execution or Non-Displayed Trade message will be published for each order that traded.
     */
    OPTIONS_CROSS_TRADE_MESSAGE(311),

    /**
     * In the event that an earlier trade has been reported in error, an Options Trade Cancel message is published.
     */
    OPTIONS_TRADE_CANCEL_MESSAGE(312),

    /**
     * The outright series summary message is published every 60 seconds, on a separate multicast channel from the main feed.
     */
    OPTIONS_OUTRIGHT_SERIES_SUMMARY_MESSAGE(323);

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
