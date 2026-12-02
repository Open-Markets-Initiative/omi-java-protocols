package omi.flyweights.a2x.a2xequities.snapshot.amd.v2_5.enums;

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
     * During the MaC phase, A2X will publish the volume of the first 5 valid best bid and offer orders per security in chronological order using the MaC Book Entry Message.
     */
    MAC_BOOK_ENTRY_MESSAGE((short) 18);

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
