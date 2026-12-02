package omi.flyweights.nyse.amexoptions.complexfeed.xdp.v1_3_a.enums;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The Complex Quote message is a two-sided message providing best bid and offer limits of orders on complex symbols with aggregated volumes at each limit.
     */
    COMPLEX_QUOTE_MESSAGE(423),

    /**
     * The Complex Trade message is used to publish all complex Last Sales.
     */
    COMPLEX_TRADE_MESSAGE(425),

    /**
     * The Complex Crossing RFQ (Request for Quote) message is sent out in the event of a COA auction on a complex order.
     */
    COMPLEX_CROSSING_RFQ_MESSAGE(429),

    /**
     * Complex Cube Rfq Message
     */
    COMPLEX_CUBE_RFQ_MESSAGE(472),

    /**
     * The Complex Status message is used to inform the subscribers of changes in symbol status of a complex symbol.
     */
    COMPLEX_STATUS_MESSAGE(433),

    /**
     * The Refresh Complex Quote message is sent in the event no quote messages are published for the symbol for 2 consecutive minutes.
     */
    REFRESH_COMPLEX_QUOTE_MESSAGE(511),

    /**
     * The Refresh Complex Trade message is sent in the event no Complex Trade messages are published for the symbol for 2 consecutive minutes.
     */
    REFRESH_COMPLEX_TRADE_MESSAGE(513),

    /**
     * The Complex Symbol Definition message provides a description of the legs in a Complex symbol, and specifies its Complex symbol ID, which is unique for its stream. If the same symbol ID appears in a different stream, it represents a different Complex symbol.
     */
    COMPLEX_SYMBOL_DEFINITION_MESSAGE(439),

    /**
     * In all multicast channels, a Stream ID Message is sent immediately after each packet header to uniquely identify the source or Stream ID of the data in the packet.
     */
    STREAM_ID_MESSAGE(455),

    /**
     * This message is sent to reset the Message Sequence Number at start of day, or in response to failures.
     */
    SEQUENCE_NUMBER_RESET_MESSAGE(1);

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
