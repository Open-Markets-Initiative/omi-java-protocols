package omi.flyweights.lseg.lse24.level2mbprecovery.gtp.v1_0.enums;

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
     * Used by the client to request data on the recovery channel.
     */
    RECOVERY_REQUEST_MESSAGE((short) 129),

    /**
     * Used by the server to accept or reject a login request to the replay or recovery channel.
     */
    LOGIN_RESPONSE_MESSAGE((short) 2),

    /**
     * Used by the server to respond to a snapshot request on the Snapshot channel.
     */
    RECOVERY_RESPONSE_MESSAGE((short) 130),

    /**
     * Used by the server to indicate the successful completion of servicing a message replay or a recovery request.
     */
    REPLAY_AND_RECOVERY_COMPLETE_MESSAGE((short) 131),

    /**
     * Sent to indicate the start and end of the day.
     */
    SYSTEM_EVENT_MESSAGE((short) 83),

    /**
     * Used to communicate scheduled and unscheduled session changes. When sent in the recovery channel, used to indicate the current trading status of an instrument.
     */
    INSTRUMENT_STATUS_MESSAGE((short) 72),

    /**
     * Indicates the first price point of a given side of an MBP snapshot.
     */
    ADD_ORDER_MBP_MESSAGE((short) 102),

    /**
     * Used to indicate individual price points of an MBP snapshot.
     */
    ADD_ORDER_SHORT_MBP_MESSAGE((short) 103),

    /**
     * Sent to instruct recipients to remove all orders from the order book for the specified instrument.
     */
    ORDER_BOOK_CLEAR_MESSAGE((short) 121),

    /**
     * Sent to indicate trades executed on supported markets.
     */
    TRADE_MESSAGE((short) 80),

    /**
     * Used to disseminate reference data information of equity instruments.
     */
    INSTRUMENT_DIRECTORY_EXTENDED_MESSAGE((short) 82),

    /**
     * A snapshot of an instrument's statistics that is used for recovery.
     */
    STATISTICS_SNAPSHOT_MESSAGE((short) 107);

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
