package omi.flyweights.eurex.t7.xti.fbe.v12_0.enums;

/**
 * Defines the MessageEventSource values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageEventSource {

    /**
     * Broadcast to initiator
     */
    BROADCAST_TO_INITIATOR('I'),

    /**
     * Broadcast to approver
     */
    BROADCAST_TO_APPROVER('A'),

    /**
     * Broadcast to requestor
     */
    BROADCAST_TO_REQUESTER('R'),

    /**
     * Broadcast to quote submitter
     */
    BROADCAST_TO_QUOTE_SUBMITTER('Q');

    private static final MessageEventSource[] BY_WIRE = new MessageEventSource[256];

    static {
        for (MessageEventSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageEventSource(char wire) {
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
    public static MessageEventSource get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
