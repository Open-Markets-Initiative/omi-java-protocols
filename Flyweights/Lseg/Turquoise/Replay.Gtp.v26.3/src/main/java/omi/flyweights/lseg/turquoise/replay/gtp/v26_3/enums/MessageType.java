package omi.flyweights.lseg.turquoise.replay.gtp.v26_3.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Used by the client to log in to the replay or recovery channel.
     */
    LOGIN_REQUEST_MESSAGE((short) 1),

    /**
     * Used by the client to request a retransmission of messages on the replay channel.
     */
    REPLAY_REQUEST_MESSAGE((short) 3),

    /**
     * Used by the server to accept or reject a login request to the replay or recovery channel.
     */
    LOGIN_RESPONSE_MESSAGE((short) 2),

    /**
     * Used by the server to respond to a retransmission request on the replay channel.
     */
    REPLAY_RESPONSE_MESSAGE((short) 4),

    /**
     * Used by the server to indicate the successful completion of servicing a message replay or a recovery request.
     */
    REPLAY_AND_RECOVERY_COMPLETE_MESSAGE((short) 131),

    /**
     * Sent to indicate the start and end of the day.
     */
    SYSTEM_EVENT_MESSAGE((short) 83),

    /**
     * Used to disseminate a common and limited set of data for all configured instrument types, except strategy instruments, on the real-time channels
     */
    INSTRUMENT_DIRECTORY_MESSAGE((short) 112),

    /**
     * Used to communicate scheduled and unscheduled session changes
     */
    INSTRUMENT_STATUS_MESSAGE((short) 72),

    /**
     * Sent to instruct recipients to add a new displayable order to the retrospective order book
     */
    ADD_ORDER_INCREMENTAL_MESSAGE((short) 70),

    /**
     * Sent to instruct recipients to update an order's price and/or size on the retrospective order book
     */
    MODIFY_ORDER_MESSAGE((short) 85),

    /**
     * Sent to instruct recipients to delete an order from the retrospective order book
     */
    DELETE_ORDER_MESSAGE((short) 68),

    /**
     * Used to update the level 1 service following any change to the consolidated Best Bid and Offer
     */
    TOP_OF_BOOK_MESSAGE((short) 105),

    /**
     * Sent to instruct recipients to remove all orders from the order book for the specified instrument
     */
    ORDER_BOOK_CLEAR_MESSAGE((short) 121),

    /**
     * Sent to indicate trades executed on supported markets
     */
    TRADE_MESSAGE((short) 80),

    /**
     * Sent to indicate a cross trade execution
     */
    TRADE_CROSS_MESSAGE((short) 113),

    /**
     * Contains a set of statistics that are updated frequently, usually as a result of executions
     */
    STATISTICS_MESSAGE((short) 119),

    /**
     * Contains a set of statistics that are not updated frequently
     */
    STATISTICS_UPDATE_MESSAGE((short) 106),

    /**
     * Sent to represent different types of MiFID compliant trades published by markets
     */
    MIFID_II_TRADE_MESSAGE((short) 81),

    /**
     * Sent to indicate a MiFID compliant cross trade
     */
    MIFID_II_TRADE_CROSS_MESSAGE((short) 86),

    /**
     * Trade Summary message is used to disseminate results of multi and single fill trade events
     */
    TRADE_SUMMARY_MESSAGE((short) 87),

    /**
     * Used to disseminate additional statistics including order book activity statistics
     */
    ANALYTICS_MESSAGE((short) 97),

    /**
     * Aggregated order book price level update published on the MiFID II Pre Trade service
     */
    MIFID_II_ORDER_BOOK_UPDATE_MESSAGE((short) 98);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
