package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_h.enums;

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
     * This message will be sent over the Retransmission multicast channels to inform clients of unavailability of a range of messages (or part of a range) for which they may have requested a retransmission.
     */
    MESSAGE_UNAVAILABLE_MESSAGE(31),

    /**
     * An Add Order message is published when a new visible order has been received and added to the book.
     */
    ADD_ORDER_MESSAGE(100),

    /**
     * A Modify Order message is sent when the price or volume of an order is changed.
     */
    MODIFY_ORDER_MESSAGE(101),

    /**
     * A Delete Order message is published when an order is taken off of the book.
     */
    DELETE_ORDER_MESSAGE(102),

    /**
     * An Order Execution message is sent when an order is partially or fully executed.
     */
    ORDER_EXECUTION_MESSAGE(103),

    /**
     * A Replace Order message is published when a cancel/replace order is received and executed.
     */
    REPLACE_ORDER_MESSAGE(104),

    /**
     * Imbalance messages are published once a second during auctions to update price and volume information.
     */
    IMBALANCE_MESSAGE(105),

    /**
     * The Add Order Refresh message can be sent in either of two contexts: refresh response or symbol refresh.
     */
    ADD_ORDER_REFRESH_MESSAGE(106),

    /**
     * A Non Displayed Trade message is sent as a result of a match between two non-displayed orders.
     */
    NON_DISPLAYED_TRADE_MESSAGE(110),

    /**
     * A Cross Trade message is published on completion of a crossing auction.
     */
    CROSS_TRADE_MESSAGE(111),

    /**
     * In the event that an earlier trade has been reported in error, a Trade Cancel message is sent.
     */
    TRADE_CANCEL_MESSAGE(112),

    /**
     * In the event that an earlier Cross Trade has been reported in error, a Cross Correction message is sent.
     */
    CROSS_CORRECTION_MESSAGE(113),

    /**
     * Published when RPI interest is added or removed between the best bid and best offer price.
     */
    RETAIL_PRICE_IMPROVEMENT_MESSAGE(114);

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
