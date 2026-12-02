package omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.enums;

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
     * The bundle start and end messages are published when a group of messages is generated within the same sequencer cycle. MD Bundle Start is sent at the beginning of the cycle, before any associated messages are published.
     */
    MD_BUNDLE_START_MESSAGE((short) 34),

    /**
     * Md Bundle End is sent at the conclusion of the bundle to indicate that all messages generated during the sequencer cycle have now been published.
     */
    MD_BUNDLE_END_MESSAGE((short) 35),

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
     * If a trade has been declared erroneous by Aquis then a Trade Bust message is published.
     */
    TRADE_BUST_MESSAGE((short) 6),

    /**
     * A series of Tick Table Data messages are published pre-market to specify the dynamic tick tables and static ticks that apply to the securities traded on Aquis.
     */
    TICK_TABLE_DATA_MESSAGE((short) 7),

    /**
     * A series of Security Definition messages are published pre-market to identify the securities traded on Aquis (those relevant to the particular feed e.g. Euronext securities).
     */
    SECURITY_DEFINITION_MESSAGE((short) 8),

    /**
     * The Security Status message is published when the trading status of a security changes or when there is a change to the status of the market on Aquis to which the security belongs.
     */
    SECURITY_STATUS_MESSAGE((short) 9),

    /**
     * During the AoD this message is used to publish the indicative price and indicative matched volume.
     */
    AOD_UPDATE_MESSAGE((short) 17),

    /**
     * During the MaC this message is used to publish the indicative price from the buy and sell order totals.
     */
    MAC_UPDATE_MESSAGE((short) 16);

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
