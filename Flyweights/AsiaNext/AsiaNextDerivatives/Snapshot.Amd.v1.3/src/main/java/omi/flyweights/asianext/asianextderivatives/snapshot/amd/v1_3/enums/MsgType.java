package omi.flyweights.asianext.asianextderivatives.snapshot.amd.v1_3.enums;

/**
 * Message type identifier
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * A Snapshot Start message is published as the first message in a snapshot to identify the sequence number in the continuous stream that this snapshot relates to.
     */
    SNAPSHOT_START_MESSAGE((short) 10),

    /**
     * A Book Status message is published to report the trading and market status of each security and the number of open orders on the order book for the security at the time of the snapshot.
     */
    BOOK_STATUS_MESSAGE((short) 11),

    /**
     * An appropriate number of Book Entry messages is published after each Book Status message to provide details of each order and allow the book to be built.
     */
    BOOK_ENTRY_MESSAGE((short) 12),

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
    SECURITY_STATUS_MESSAGE((short) 9),

    /**
     * The Sequence Number Reset is published when AsiaNext initiates a seqNo reset.
     */
    SEQUENCE_NUMBER_RESET_MESSAGE((short) 29);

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
