package omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.enums;

/**
 * Whether the message is a retransmission or a duplicate, blank for a normal message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageFlag {

    /**
     * Re-transmitted message
     */
    RETRANSMITTED_MESSAGE('R'),

    /**
     * Duplicated message
     */
    DUPLICATED_MESSAGE('D');

    private static final MessageFlag[] BY_WIRE = new MessageFlag[256];

    static {
        for (MessageFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageFlag(char wire) {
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
    public static MessageFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
