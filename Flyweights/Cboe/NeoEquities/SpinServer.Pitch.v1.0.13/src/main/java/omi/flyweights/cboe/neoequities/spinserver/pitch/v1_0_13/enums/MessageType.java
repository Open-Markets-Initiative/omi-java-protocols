package omi.flyweights.cboe.neoequities.spinserver.pitch.v1_0_13.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The first message the Member process sends to the Spin Server after connection to the Spin Server is established. Failure to login before sending any other message type will result in the connection being dropped by the Spin Server. The format is identical to the GRP Login message.
     */
    LOGIN_MESSAGE((short) 1),

    /**
     * Sent by the Spin Server to a Member's process in response to a Login message. The Status field reflects an accepted login or the reason the session was not accepted. If login fails, the connection will be dropped after the Login Response message is sent.
     */
    LOGIN_RESPONSE_MESSAGE((short) 2),

    /**
     * Sent once per second and indicates through what sequence number a spin is available.
     */
    SPIN_IMAGE_AVAILABLE_MESSAGE((short) 128),

    /**
     * Used by a Member's process to request transmission of a spin of the unit's order book.
     */
    SPIN_REQUEST_MESSAGE((short) 129),

    /**
     * Sent in response to a Member's Spin Request message indicating whether a spin will be sent.
     */
    SPIN_RESPONSE_MESSAGE((short) 130),

    /**
     * Indicates that all messages for the spin requested have been sent. A Spin Finished message is only sent if a Spin Request was not rejected. Upon receipt of a Spin Finished message, any buffered multicast messages should be applied to the Member's copy of the book to make it current.
     */
    SPIN_FINISHED_MESSAGE((short) 131),

    /**
     * Used by a Member's process to request transmission of this unit's Instrument Directory messages.
     */
    INSTRUMENT_DEFINITION_REQUEST_MESSAGE((short) 132),

    /**
     * Indicates whether a spin will be sent in response to a Member's Instrument Definition Request message.
     */
    INSTRUMENT_DEFINITION_RESPONSE_MESSAGE((short) 133),

    /**
     * Indicates that all messages for the spin requested have been sent. An Instrument Definition Finished message is only sent if an Instrument Definition Request was not rejected.
     */
    INSTRUMENT_DEFINITION_FINISHED_MESSAGE((short) 134),

    /**
     * Used by a Member's process to request transmission of this unit's Trade, Trade Break, and Trade Correction messages. Note Order Executed messages will be converted to Trade messages.
     */
    TRADE_REPLAY_REQUEST_MESSAGE((short) 135),

    /**
     * Indicates whether a spin will be sent in response to a Member's Trade Replay Request message.
     */
    TRADE_REPLAY_RESPONSE_MESSAGE((short) 136),

    /**
     * Indicates that all messages for the spin requested have been sent. A Trade Replay Finished message is only sent if a Trade Replay Request message was not rejected.
     */
    TRADE_REPLAY_FINISHED_MESSAGE((short) 137);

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
