package omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_14.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Instructs feed recipients to clear all orders for the Cboe Canada order book in the unit specified in the Sequenced Unit Header. Distributed in rare recovery events such as a data center fail-over.
     */
    UNIT_CLEAR_MESSAGE((short) 151),

    /**
     * Disseminates information for each symbol. A separate Trading Status message indicates the status of each symbol. If no Trading Status message is received for a symbol, it is assumed to be Suspended.
     */
    INSTRUMENT_DIRECTORY_MESSAGE((short) 96),

    /**
     * Indicates the current trading status of a security on the Cboe Canada NEO system. Sequenced Trading Status messages are sent upon system startup for all active securities with Trading Status = S (suspended).
     */
    TRADING_STATUS_MESSAGE((short) 97),

    /**
     * Represents a newly accepted order on Cboe Canada NEO. It includes a unique Order Id assigned by Cboe Canada NEO to the order.
     */
    ADD_ORDER_MESSAGE((short) 98),

    /**
     * Sent when a visible order on Cboe Canada NEO is partially reduced. Orders that are reduced in size do not lose priority.
     */
    REDUCE_SIZE_MESSAGE((short) 99),

    /**
     * Sent whenever a booked order is cancelled or leaves the order book. The Order Id refers to the Order Id of the original Add Order message. An order that is deleted from the book may return to the book later. Therefore, a Delete Order message does not indicate that a given Order Id will not be sent again on a subsequent Add Order message. Members should be prepared to handle this scenario.
     */
    DELETE_ORDER_MESSAGE((short) 100),

    /**
     * Sent whenever an open order is visibly modified. The Order Id refers to the Order Id of the original Add Order message. Modify Order messages appearing to be no ops will still lose priority.
     */
    MODIFY_ORDER_MESSAGE((short) 101),

    /**
     * Sent when a visible order on Cboe Canada NEO is executed in whole or in part. The execution price equals the order price found in the original Add Order message or the order price in the latest Modify Order message referencing the Order Id.
     */
    ORDER_EXECUTED_MESSAGE((short) 102),

    /**
     * Provides information about executions of orders not displayed on any Cboe Canada trading book. Trade messages may also provide information about displayed orders that are traded at a price other than their displayed price. Trade messages do not alter the book and can be ignored if messages are being used solely to build a book.
     */
    TRADE_MESSAGE((short) 103),

    /**
     * Sent whenever an execution on Cboe Canada NEO is cancelled. Applications that simply build a Cboe Canada NEO book can ignore Trade Break messages.
     */
    TRADE_BREAK_MESSAGE((short) 104),

    /**
     * Sent whenever an execution on Cboe Canada NEO is corrected. Applications that simply build a Cboe Canada NEO book can ignore Trade Correction messages.
     */
    TRADE_CORRECTION_MESSAGE((short) 105),

    /**
     * Disseminates price and size information and Composite Market bid and offer prices during Opening Call, Closing Call, and reopening call (halt). Auction Update messages are sent during an auction period, unless in a delayed closing.
     */
    AUCTION_UPDATE_MESSAGE((short) 107),

    /**
     * Disseminates the results of an Opening Call, Closing Call, or reopening call (Halt) on Cboe Canada NEO. An Auction Summary message for each Cboe Canada Listed Security is sent at the conclusion of its Opening Call and represents the Cboe official Opening Price (or Closing Price).
     */
    AUCTION_SUMMARY_MESSAGE((short) 108),

    /**
     * Sent for each unit when the unit shuts down. No additional sequenced messages will be delivered for this unit, but heartbeats from the unit may be received.
     */
    END_OF_SESSION_MESSAGE((short) 45);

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
