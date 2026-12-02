package omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.enums;

/**
 * Message type identifier
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * The Heartbeat message carries no data; it is simply a message header with msgType of 1.
     */
    HEARTBEAT_MESSAGE((short) 1),

    /**
     * The Sequence Number Reset is published when AsiaNext initiates a seqNo reset.
     */
    SEQUENCE_NUMBER_RESET_MESSAGE((short) 29),

    /**
     * The Order Add message is published when order quantity is posted to the order book for a particular security.
     */
    ORDER_ADD_MESSAGE((short) 2),

    /**
     * The Order Cancel message is published when a visible order is removed from the book.
     */
    ORDER_CANCEL_MESSAGE((short) 3),

    /**
     * The Order Modify message is published when a visible order is modified by the client (change of price and/or quantity).
     */
    ORDER_MODIFY_MESSAGE((short) 4),

    /**
     * Whenever an order trades, partially or fully, a Trade message is published.
     */
    TRADE_MESSAGE((short) 5),

    /**
     * If a trade has been declared erroneous by AsiaNext then a Trade Bust message is published.
     */
    TRADE_BUST_MESSAGE((short) 6),

    /**
     * A series of Tick Table Data messages are published to specify the dynamic tick tables and static ticks that apply to the securities traded on AsiaNext.
     */
    TICK_TABLE_DATA_MESSAGE((short) 7),

    /**
     * Security Definition messages are published to identify the securities traded on AsiaNext.
     */
    SECURITY_DEFINITION_MESSAGE((short) 8),

    /**
     * Security Definition messages are published to identify the Futures securities traded on AsiaNext.
     */
    SECURITY_DEFINITION_FUTURES_MESSAGE((short) 30),

    /**
     * Security Definition messages are published to identify the Option securities traded on AsiaNext.
     */
    SECURITY_DEFINITION_OPTIONS_MESSAGE((short) 32),

    /**
     * The Security Status message is published when the trading status of a security changes or when there is a change to the status of the market on AsiaNext to which the security belongs.
     */
    SECURITY_STATUS_MESSAGE((short) 9);

    private static final MsgType[] BY_WIRE = new MsgType[256];

    static {
        for (MsgType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MsgType(short wire) {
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
    public static MsgType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
