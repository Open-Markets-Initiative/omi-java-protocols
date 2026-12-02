package omi.flyweights.iex.iexequities.deep.snap.v1_6.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * The Snapshot Request message is sent from the client to the Deep Snap server to authenticate and request a Snapshot Response
     */
    SNAPSHOT_REQUEST_MESSAGE('r'),

    /**
     * Sent by the Deep Snap server to the client when a Snapshot Request is rejected
     */
    ERROR_RESPONSE_MESSAGE('e'),

    /**
     * First message of a Snapshot Response sent from the Deep Snap server when a Snapshot Request is successful
     */
    SNAPSHOT_START_MESSAGE('s'),

    /**
     * Carries one complete Deep feed message wrapped with an IexTp header providing Deep feed sequencing and timing information
     */
    SNAPSHOT_DATA_MESSAGE('d'),

    /**
     * Final message of a Snapshot Response, carries the sequence number at which the snapshot was created
     */
    SNAPSHOT_END_MESSAGE('x');

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
