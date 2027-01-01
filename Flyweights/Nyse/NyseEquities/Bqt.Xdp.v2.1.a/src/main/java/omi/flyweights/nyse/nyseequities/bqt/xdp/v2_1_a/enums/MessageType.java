package omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.enums;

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
    CONSOLIDATED_SYMBOL_CLEAR_MESSAGE(32),

    /**
     * This message is sent on both the BBO feed and the Trades feed from the Arca market only.
     */
    CONSOLIDATED_TRADING_SESSION_CHANGE_MESSAGE(33),

    /**
     * This message is sent on both the BBO feed and the Trades feed. This message will be sent to inform the subscribers of Trading Halts on the securities traded. The Market ID allows clients to know which exchange is involved.
     */
    CONSOLIDATED_SECURITY_STATUS_MESSAGE(34),

    /**
     * The first message in each packet of refresh messages published over the Refresh multicast channels is of this type.
     */
    REFRESH_HEADER_MESSAGE(35),

    /**
     * This message is sent when an event causes a change in one or both sides of the BBO.
     */
    BQT_MESSAGE(142),

    /**
     * This message is sent when an event causes a change in only one side of a BBO.
     */
    CONSOLIDATED_SINGLE_SIDED_QUOTE_MESSAGE(143),

    /**
     * The Trade messages provided on the Trades feed are the same Trade messages provided to the Cta. All Trades are passed through and marked with the originating Market ID.
     */
    CONSOLIDATED_TRADE_MESSAGE(220),

    /**
     * This message is sent when a trade is cancelled
     */
    CONSOLIDATED_TRADE_CANCEL_BUST_MESSAGE(221),

    /**
     * This message is sent when a trade is corrected
     */
    CONSOLIDATED_TRADE_CORRECTION_MESSAGE(222),

    /**
     * The stock summary message is sent every 1 minute regardless of whether there is a change to a particular value or not. In the event that there is no volume on the stock, the stock summary message will not be disseminated.
     */
    CONSOLIDATED_STOCK_SUMMARY_MESSAGE(229),

    /**
     * Published on consolidated volume channels
     */
    CONSOLIDATED_VOLUME_MESSAGE(240);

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
