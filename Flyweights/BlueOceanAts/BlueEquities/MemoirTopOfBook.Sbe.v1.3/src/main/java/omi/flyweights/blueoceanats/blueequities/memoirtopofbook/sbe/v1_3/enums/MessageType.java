package omi.flyweights.blueoceanats.blueequities.memoirtopofbook.sbe.v1_3.enums;

/**
 * The kind of datagram that follows the header, a heartbeat, a session shutdown or a sequenced message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Sent periodically to say the data session is active and connectivity is unbroken, and to expose loss when traffic is quiet; it carries no payload and does not advance the sequence
     */
    HEARTBEAT_MESSAGE((short) 0),

    /**
     * Replaces the heartbeat once no further sequenced messages will be sent for the session; repeated so every client sees it, carries no payload and does not advance the sequence
     */
    SESSION_SHUTDOWN_MESSAGE((short) 1),

    /**
     * Carries one or more business messages, the message count followed by that many length prefixed payloads
     */
    SEQUENCED_MESSAGE((short) 2);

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
