package omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums;

/**
 * Message Continuation Marker
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageContinuation {

    /**
     * The Message Is Not The Last Message Information Of The Composition Of The Index Portfolio
     */
    THE_MESSAGE_IS_NOT_THE_LAST_MESSAGE_INFORMATION_OF_THE_COMPOSITION_OF_THE_INDEX_PORTFOLIO('0'),

    /**
     * The Message Is The Last Message Information Of The Composition Of The Index Portfolio
     */
    THE_MESSAGE_IS_THE_LAST_MESSAGE_INFORMATION_OF_THE_COMPOSITION_OF_THE_INDEX_PORTFOLIO('1');

    private static final MessageContinuation[] BY_WIRE = new MessageContinuation[256];

    static {
        for (MessageContinuation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageContinuation(char wire) {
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
    public static MessageContinuation get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
