package omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.enums;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Sent to reset the Message Sequence Number at start of day, or in response to failure recoveries.
     */
    SEQUENCE_NUMBER_RESET_MESSAGE(1),

    /**
     * Sent at the start of every second during periods of active data publication.
     */
    SOURCE_TIME_REFERENCE_MESSAGE(2),

    /**
     * Published over the real-time data channels at system startup or in the context of a refresh sequence. Provides referential data for a single specified symbol or underlying symbol.
     */
    SYMBOL_INDEX_MAPPING_MESSAGE(3),

    /**
     * In case of a failure and recovery, the publisher may send a full state refresh for every symbol or series affected, preceded by a Symbol Clear message.
     */
    SYMBOL_CLEAR_MESSAGE(32),

    /**
     * Informs clients of changes in the status of a specific security or underlying symbol, such as Trading Halts, Short Sale Restriction state changes, etc.
     */
    SECURITY_STATUS_MESSAGE(34),

    /**
     * Published over the real-time data channels at system startup or in the context of a refresh sequence. Provides referential data for a single specified options outright series.
     */
    OUTRIGHT_SERIES_INDEX_MAPPING_MESSAGE(50),

    /**
     * Informs clients of changes in the status of a specific option outright series and complex series, such as Trading Halts.
     */
    OPTIONS_STATUS_MESSAGE(51),

    /**
     * Published over the real-time data channels at system startup or in the context of a refresh sequence. Provides referential data for a single specified options complex series.
     */
    COMPLEX_SERIES_INDEX_MAPPING_MESSAGE(60),

    /**
     * Sent by clients via TCP/IP to request retransmission of missed messages.
     */
    RETRANSMISSION_REQUEST_MESSAGE(10),

    /**
     * The first message in each packet of refresh messages published over the Refresh multicast channels.
     */
    REFRESH_HEADER_MESSAGE(35),

    /**
     * Sent by clients via TCP/IP to request a refresh of the state of one or all symbols in a specific channel.
     */
    REFRESH_REQUEST_MESSAGE(15),

    /**
     * Sent by clients via TCP/IP requesting the Symbol Index Mapping messages for one or all symbols in a specified channel.
     */
    SYMBOL_INDEX_MAPPING_REQUEST_MESSAGE(13),

    /**
     * Sent over the Retransmission multicast channels to inform clients of unavailability of a range of messages.
     */
    MESSAGE_UNAVAILABLE_MESSAGE(31),

    /**
     * Sent immediately via TCP/IP in response to the client's request for retransmission, refresh or Symbol Mapping messages.
     */
    REQUEST_RESPONSE_MESSAGE(11),

    /**
     * Clients who remain connected to the Retransmission Server intraday must respond to a Heartbeat with a Heartbeat Response message within 5 seconds.
     */
    HEARTBEAT_RESPONSE_MESSAGE(12),

    /**
     * Two-sided message providing best bid and offer limits of orders on complex symbols with aggregated volumes at each limit.
     */
    OPTIONS_QUOTE_MESSAGE(340),

    /**
     * Used to publish the complex Last Sales.
     */
    OPTIONS_TRADE_MESSAGE(320),

    /**
     * Pass-through message from the matching engine published for both Outright and Complex series in the event of a COA auction or a CUBE auction on complex orders.
     */
    SERIES_RFQ_MESSAGE(307);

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
