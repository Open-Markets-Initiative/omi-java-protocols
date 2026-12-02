package omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_13.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The Time Reference message is used to provide a midnight reference point for recipients of the feed. It is sent whenever the system starts up and when the system crosses a midnight boundary.
     */
    TIME_REFERENCE_MESSAGE((short) 177),

    /**
     * A Time message is immediately generated and sent when there is a PITCH event for a given clock second.
     */
    TIME_MESSAGE((short) 32),

    /**
     * The Unit Clear message instructs feed recipients to clear all orders for the CFE book in the unit specified in the Sequenced Unit Header message header.
     */
    UNIT_CLEAR_MESSAGE((short) 151),

    /**
     * The Futures Instrument Definition message can be sent as a sequenced message or an un-sequenced message. It is sent as a sequenced message when the system starts up at the beginning of a trading session or an the instrument is created or modified during a trading day.
     */
    FUTURES_INSTRUMENT_DEFINITION_MESSAGE((short) 187),

    /**
     * The Futures Variance Symbol Mapping message is used to disseminate symbol reference data for S&amp;P 500 Variance Futures (VA Futures) symbols.
     */
    FUTURES_VARIANCE_SYMBOL_MAPPING_MESSAGE((short) 250),

    /**
     * The Price Limits message is sent out at the start of a session for products subject to price limits per the contract specifications.
     */
    PRICE_LIMITS_MESSAGE((short) 190),

    /**
     * An Add Order message represents a newly accepted visible order on the CFE book.
     */
    ADD_ORDER_LONG_MESSAGE((short) 33),

    /**
     * An Add Order message represents a newly accepted visible order on the CFE book.
     */
    ADD_ORDER_SHORT_MESSAGE((short) 34),

    /**
     * Order Executed messages are sent when an order on the CFE book is executed in whole or in part.
     */
    ORDER_EXECUTED_MESSAGE((short) 35),

    /**
     * Reduce Size messages are sent when a visible order on the CFE book is partially reduced.
     */
    REDUCE_SIZE_LONG_MESSAGE((short) 37),

    /**
     * Reduce Size messages are sent when a visible order on the CFE book is partially reduced.
     */
    REDUCE_SIZE_SHORT_MESSAGE((short) 38),

    /**
     * The Modify Order message is sent whenever an open order is visibly modified. The Order Id refers to the Order Id of the original Add Order message.
     */
    MODIFY_ORDER_LONG_MESSAGE((short) 39),

    /**
     * The Modify Order message is sent whenever an open order is visibly modified. The Order Id refers to the Order Id of the original Add Order message.
     */
    MODIFY_ORDER_SHORT_MESSAGE((short) 40),

    /**
     * The Delete Order message is sent whenever a booked order is cancelled or leaves the order book.
     */
    DELETE_ORDER_MESSAGE((short) 41),

    /**
     * The Trade message provides information about executions that occur off of the CFE book (such as ECRP/Block trades). Trade messages are necessary to calculate CFE execution data.
     */
    TRADE_LONG_MESSAGE((short) 42),

    /**
     * The Trade message provides information about executions that occur off of the CFE book (such as ECRP/Block trades). Trade messages are necessary to calculate CFE execution data.
     */
    TRADE_SHORT_MESSAGE((short) 43),

    /**
     * The Transaction Begin message indicates any subsequent messages, up to the accompanying Transaction End message, are all part of the same transaction block.
     */
    TRANSACTION_BEGIN_MESSAGE((short) 188),

    /**
     * The Transaction End message indicates that a transaction indicated by a previous Transaction Begin message has completed.
     */
    TRANSACTION_END_MESSAGE((short) 189),

    /**
     * The Trade Break message is sent whenever an execution on CFE is broken.
     */
    TRADE_BREAK_MESSAGE((short) 44),

    /**
     * Settlement messages are used to provide information concerning indicative, approved, or corrected daily and final settlement prices for CFE products.
     */
    SETTLEMENT_MESSAGE((short) 185),

    /**
     * The Open Interest message is sent to communicate a symbol's open interest, usually for the prior trading date.
     */
    OPEN_INTEREST_MESSAGE((short) 211),

    /**
     * The End of Day Summary message is sent immediately after trading ends for a symbol. No more Market Update messages will follow an End of Day Summary message for a particular symbol.
     */
    END_OF_DAY_SUMMARY_MESSAGE((short) 186),

    /**
     * The Trading Status message is used to indicate the current trading status of a Futures contract.
     */
    TRADING_STATUS_MESSAGE((short) 49),

    /**
     * The End of Session message is sent for each unit when the unit shuts down. No more sequenced messages will be delivered for this unit, but heartbeats from the unit may be received.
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
