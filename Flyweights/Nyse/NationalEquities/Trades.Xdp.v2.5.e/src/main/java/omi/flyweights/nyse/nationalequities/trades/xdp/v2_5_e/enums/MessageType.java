package omi.flyweights.nyse.nationalequities.trades.xdp.v2_5_e.enums;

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
     * For high-volume feeds, this message is sent at the start of every second during periods of active data publication. The client can concatenate the SourceTime field with the SourceTimeNS field in subsequent market data messages to get full 8-byte Matching Engine event timestamps.
     */
    SOURCE_TIME_REFERENCE_MESSAGE(2),

    /**
     * This message is published over the real-time data channels at system startup or in the context of a refresh sequence after a Matching Engine or Pillar Publisher failover. It provides referential data for a single specified symbol.
     */
    SYMBOL_INDEX_MAPPING_MESSAGE(3),

    /**
     * In case of a failure and recovery of a Matching Engine or an Pillar Publisher, the publisher may send a full state refresh for every symbol affected. This unrequested refresh is preceded by a Symbol Clear message. The client should react to receipt of a Symbol Clear message by clearing all state information for the specified symbol in anticipation of receiving a full state refresh.
     */
    SYMBOL_CLEAR_MESSAGE(32),

    /**
     * This message informs clients of changes in the status of a specific security, such as Trading Halts, Short Sale Restriction state changes, etc.
     */
    SECURITY_STATUS_MESSAGE(34),

    /**
     * Clients who have experienced a sequence number gap and need a retransmission of the missed messages should send a Retransmission Request message via TCP to the Request Controller.
     */
    RETRANSMISSION_REQUEST_MESSAGE(10),

    /**
     * This message is sent by clients via TCP/IP requesting the Symbol Index Mapping messages for one or all symbols in a specified channel.
     */
    SYMBOL_INDEX_MAPPING_REQUEST_MESSAGE(13),

    /**
     * Clients who have experienced a failure and need a refresh of the state of one or all symbols in a specific channel should send a Refresh Request message via TCP to the Request Controller.
     */
    REFRESH_REQUEST_MESSAGE(15),

    /**
     * This message will be sent over the Retransmission multicast channels to inform clients of unavailability of a range of messages (or part of a range) for which they may have requested a retransmission.
     */
    MESSAGE_UNAVAILABLE_MESSAGE(31),

    /**
     * The first message in each packet of refresh messages published over the Refresh multicast channels is of this type.
     */
    REFRESH_HEADER_MESSAGE(35),

    /**
     * This message will be sent immediately via TCP/IP in response to the client's request for retransmission, refresh or Symbol Mapping messages.
     */
    REQUEST_RESPONSE_MESSAGE(11),

    /**
     * Clients who remain connected to the Retransmission Server intraday must respond to a Heartbeat with a Heartbeat Response message within 5 seconds. If no timely client response is received, the connection will be closed.
     */
    HEARTBEAT_RESPONSE_MESSAGE(12),

    /**
     * A Trade message is sent when there is an execution on the order book.
     */
    TRADE_MESSAGE(220),

    /**
     * In the event that an earlier trade has been reported in error, a Trade Cancel message is sent.
     */
    TRADE_CANCEL_MESSAGE(221),

    /**
     * In the event that an earlier trade has been reported with one or multiple fields in error, a Trade Correction message is sent.
     */
    TRADE_CORRECTION_MESSAGE(222),

    /**
     * The stock summary message is sent every 1 minute on a separate channel from the main trades feed.
     */
    STOCK_SUMMARY_MESSAGE(223),

    /**
     * Except for the value of the Msg Type field (215), the structure of the TRF Trade Message is identical to that of the Trade Message, Msg Type 220.
     */
    TRF_TRADE_MESSAGE(215),

    /**
     * Except for the value of the Msg Type field (216), the structure of the TRF Trade Cancel Message is identical to that of the Trade Cancel Message, Msg Type 221.
     */
    TRF_TRADE_CANCEL_MESSAGE(216),

    /**
     * Except for the value of the Msg Type field (217), the structure of the TRF Trade Correction Message is identical to that of the Trade Correction Message, Msg Type 222.
     */
    TRF_TRADE_CORRECTION_MESSAGE(217),

    /**
     * If a TRF participant firm fails to report a trade on the day in which it occurs, the firm may report the trade on a subsequent day by publishing a Prior Day Trade message.
     */
    TRF_PRIOR_DAY_TRADE_MESSAGE(218),

    /**
     * If a TRF participant firm discovers that it has reported a trade with an inaccurate price or volume on a previous day, the firm may correct the trade on a subsequent day by publishing a Prior Day Trade Cancel message, followed by a Prior Day Trade.
     */
    TRF_PRIOR_DAY_TRADE_CANCEL_MESSAGE(219);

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
