package omi.flyweights.nyse.arcaoptions.deepfeed.xdp.v1_3_a.enums;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The Buy Market Depth message provides prices and aggregated volumes for each of the best three Buy levels.
     */
    OUTRIGHT_MARKET_DEPTH_BUY_MESSAGE(403),

    /**
     * The Sell Market Depth message provides prices and aggregated volumes for each of the best three Sell levels.
     */
    OUTRIGHT_MARKET_DEPTH_SELL_MESSAGE(405),

    /**
     * The Underlying Status message is used to inform the subscribers of changes in the status of an Underlying symbol.
     */
    UNDERLYING_STATUS_MESSAGE(419),

    /**
     * The Series Status message is used to inform the subscribers of changes in symbol status of an outright symbol.
     */
    OUTRIGHT_SERIES_STATUS_MESSAGE(421),

    /**
     * The Refresh Market Depth Buy message is sent in the event no Buy Market Depth messages are published for the symbol for 2 consecutive minutes.
     */
    REFRESH_OUTRIGHT_MARKET_DEPTH_BUY_MESSAGE(503),

    /**
     * The Refresh Market Depth Sell message is sent in the event no Sell Market Depth messages are published for the symbol for 2 consecutive minutes.
     */
    REFRESH_OUTRIGHT_MARKET_DEPTH_SELL_MESSAGE(505),

    /**
     * On system startup, each multicast channel sends all the symbols on its channel. Underlying Index Mapping messages are published first, followed by all Series Index Mapping messages, and for the Complex feed, Complex Symbol Definitions last of all.
     */
    UNDERLYING_INDEX_MAPPING_MESSAGE(435),

    /**
     * On system startup, each multicast channel sends all the symbols on its channel. Underlying Index Mapping messages are published first, followed by all Series Index Mapping messages, and for the Complex feed, Complex Symbol Definitions last of all.
     */
    SERIES_INDEX_MAPPING_MESSAGE(437),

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
