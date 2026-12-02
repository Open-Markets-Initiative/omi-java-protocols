package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.spin.v2_41_66.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The Login message is the first message sent to the Spin Server by a user's process after the connection to the Spin Server is established. Failure to login before sending any other message type will result in the connection being dropped by the Spin Server. The format of the Login message for the Spin Server is identical to that of the GRP.
     */
    LOGIN_MESSAGE((short) 1),

    /**
     * The Login Response message is sent by the Spin Server to a user's process in response to a Login message. The status field is used to reflect an accepted login or the reason the session was not accepted. If login fails, the connection will be dropped after the Login Response message is sent.
     */
    LOGIN_RESPONSE_MESSAGE((short) 2),

    /**
     * The Spin Image Available message is sent once per second and indicates through what sequence number a spin is available.
     */
    SPIN_IMAGE_AVAILABLE_MESSAGE((short) 128),

    /**
     * The Spin Request message is used by a user's process to request transmission of a spin of the unit's order book. See Options Specific Symbol Processing for more complete details regarding Sequence specification as well as buffering requirements.
     */
    SPIN_REQUEST_MESSAGE((short) 129),

    /**
     * The Spin Response message is sent in response to a user's Spin Request message indicating whether a spin will be sent.
     */
    SPIN_RESPONSE_MESSAGE((short) 130),

    /**
     * The Spin Finished message is sent to indicate that all messages for the spin requested have been sent. A Spin Finished message is only sent if a Spin Request message was not rejected. Upon receipt of a Spin Finished message, any buffered multicast messages should be applied to the member's copy of the book to make it current.
     */
    SPIN_FINISHED_MESSAGE((short) 131),

    /**
     * The Instrument Definition Request message is used by a user's process to request transmission of this unit's Symbol Mappings and Complex Instrument Definitions. Refer to Options Specific Symbol Processing for more complete details regarding Sequence specification as well as buffering requirements.
     */
    INSTRUMENT_DEFINITION_REQUEST_MESSAGE((short) 132),

    /**
     * The Instrument Definition Response message is sent in response to a user's Instrument Definition Request message indicating whether a spin will be sent.
     */
    INSTRUMENT_DEFINITION_RESPONSE_MESSAGE((short) 133),

    /**
     * The Instrument Definition Finished message is sent to indicate that all Symbol Mapping and Complex Instrument Definition messages for this unit have been sent. An Instrument Definition Finished message is only sent if an Instrument Definition Request message was not rejected.
     */
    INSTRUMENT_DEFINITION_FINISHED_MESSAGE((short) 134),

    /**
     * A Time message is immediately generated and sent when there is a PITCH event for a given clock second. If there is no PITCH event for a given clock second, then no Time message is sent for that second. All subsequent time offset fields for the same unit will use the new Time value as the base until another Time message is received for the same unit. The Time field is the number of seconds relative to midnight Eastern Time.
     */
    TIME_MESSAGE((short) 32),

    /**
     * The Unit Clear message instructs feed recipients to clear all orders for the Cboe book in the unit specified in the Sequenced Unit Header. This message will be sent at startup each day. It would also be distributed in certain recovery events such as a data center fail-over.
     */
    UNIT_CLEAR_MESSAGE((short) 151),

    /**
     * The Transaction Begin message indicates any subsequent messages, up to the accompanying Transaction End message, are all part of the same transaction block.
     */
    TRANSACTION_BEGIN_MESSAGE((short) 188),

    /**
     * The Transaction End message indicates that a transaction indicated by a previous Transaction Begin message has completed.
     */
    TRANSACTION_END_MESSAGE((short) 189),

    /**
     * An Add Order message represents a newly accepted visible order on the Cboe book. It includes a day-specific Order Id assigned by Cboe to the order.
     */
    ADD_ORDER_LONG_MESSAGE((short) 33),

    /**
     * An Add Order message represents a newly accepted visible order on the Cboe book. The Short variant is used when the price can be represented by a Binary Short Price and the quantity by an unsigned 16-bit integer.
     */
    ADD_ORDER_SHORT_MESSAGE((short) 34),

    /**
     * An Add Order message represents a newly accepted visible order on the Cboe book. The Expanded variant accommodates larger symbol sizes possible through the ISRA plan and includes additional attribution fields.
     */
    ADD_ORDER_EXPANDED_MESSAGE((short) 47),

    /**
     * Order Executed messages are sent when a visible order on the Cboe book is executed in whole or in part. The execution will always be at the displayed price of the resting order.
     */
    ORDER_EXECUTED_MESSAGE((short) 35),

    /**
     * Order Executed at Price/Size messages are sent when a visible order on the Cboe book is executed in whole or in part at a different price than the limit price on the original Add Order message or the limit order price in the latest Modify Order message referencing the Order Id.
     */
    ORDER_EXECUTED_AT_PRICE_SIZE_MESSAGE((short) 36),

    /**
     * Reduce Size messages are sent when a visible order on the Cboe book is partially reduced.
     */
    REDUCE_SIZE_LONG_MESSAGE((short) 37),

    /**
     * Reduce Size messages are sent when a visible order on the Cboe book is partially reduced. The Short variant is used when the canceled quantity can be represented by an unsigned 16-bit integer.
     */
    REDUCE_SIZE_SHORT_MESSAGE((short) 38),

    /**
     * The Modify Order message is sent whenever an open order is visibly modified. The Order Id refers to the Order Id of the original Add Order message.
     */
    MODIFY_ORDER_LONG_MESSAGE((short) 39),

    /**
     * The Modify Order message is sent whenever an open order is visibly modified. The Order Id refers to the Order Id of the original Add Order message. The Short variant is used when the price can be represented by a Binary Short Price and the quantity by an unsigned 16-bit integer.
     */
    MODIFY_ORDER_SHORT_MESSAGE((short) 40),

    /**
     * The Delete Order message is sent whenever a booked order is cancelled or leaves the order book.
     */
    DELETE_ORDER_MESSAGE((short) 41),

    /**
     * The Trade message provides information about executions of non-displayed orders on the Cboe book and routed executions to other trading centers.
     */
    TRADE_LONG_MESSAGE((short) 42),

    /**
     * The Trade message provides information about executions of non-displayed orders on the Cboe book and routed executions to other trading centers. The Short variant is used when the price can be represented by a Binary Short Price and the quantity by an unsigned 16-bit integer.
     */
    TRADE_SHORT_MESSAGE((short) 43),

    /**
     * The Trade message provides information about executions of non-displayed orders on the Cboe book and routed executions to other trading centers. The Expanded variant accommodates larger symbol sizes possible through the ISRA plan.
     */
    TRADE_EXPANDED_MESSAGE((short) 48),

    /**
     * The Trade Break message is sent whenever an execution on Cboe is broken. Trade breaks are rare, but can occur in the event of an erroneous execution.
     */
    TRADE_BREAK_MESSAGE((short) 44),

    /**
     * The End of Session message is sent for each unit when the unit shuts down for the trading day. This message is used as the signal that processing for the day is complete.
     */
    END_OF_SESSION_MESSAGE((short) 45),

    /**
     * A Symbol Mapping message is used to map the 6 character multicast feed symbol field to an OSI symbol and Underlying. These messages are not sequenced and are sent continuously through the day at variable rates as bandwidth allows.
     */
    SYMBOL_MAPPING_MESSAGE((short) 46),

    /**
     * The Trading Status message is used to indicate the current trading status of an options contract. A Trading Status message will be sent whenever a security's trading status changes. The Trading Status field will be used to represent the status of the RTH (9:30 a.m. ET - 4:15 p.m. ET) and Curb sessions. The GTH Trading Status field will be used to represent the status of series that trade during the GTH session. The GTH session runs from 8:15 p.m. to 9:25 a.m. ET for GTH-eligible Products (C1 only).
     */
    TRADING_STATUS_MESSAGE((short) 49),

    /**
     * The Width Update message is used to communicate opening quote width multiplier. This message will be sent in the event that the exchange decides to change the quote width multiplier on a per underlying basis.
     */
    WIDTH_UPDATE_MESSAGE((short) 210),

    /**
     * Options Auction Update messages are used to disseminate price and size information and Composite Market bid and offer prices during Opening and Re-Opening (halt) auctions on the Cboe Options Exchange.
     */
    OPTIONS_AUCTION_UPDATE_MESSAGE((short) 209),

    /**
     * Auction Summary messages are used to disseminate the results of an auction, including Opening and Re-Opening on the Cboe Options Exchange.
     */
    AUCTION_SUMMARY_MESSAGE((short) 150),

    /**
     * C1 and EDGX Options Only. Auction Notification messages are used to disseminate order details of an auction. Auctions will be available for a defined period of time known as the exposure period.
     */
    AUCTION_NOTIFICATION_MESSAGE((short) 173),

    /**
     * C1 and EDGX Options Only. Auction Cancel messages are used to disseminate the cancelation of an earlier Auction Notification message.
     */
    AUCTION_CANCEL_MESSAGE((short) 174),

    /**
     * C1 and EDGX Options Only. Auction Trade messages are used to disseminate executions resulting from an options auction.
     */
    AUCTION_TRADE_MESSAGE((short) 175),

    /**
     * C1 Only. The SOQ Strike Range Update message disseminates the minimum and maximum strike prices of the strike price range used to calculate the Special Opening Quote (SOQ) on a Volatility Settlement date.
     */
    SOQ_STRIKE_RANGE_UPDATE_MESSAGE((short) 157),

    /**
     * C1 Only. The Constituent Symbol Mapping message is used to communicate which options series are Constituent Series in a Volatility Settlement Special Opening Quote (SOQ).
     */
    CONSTITUENT_SYMBOL_MAPPING_MESSAGE((short) 158);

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
