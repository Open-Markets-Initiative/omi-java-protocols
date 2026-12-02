package omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.enums;

/**
 * The event the line reports
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * New order accepted.
     */
    NEW_ORDER_ACCEPTED_MESSAGE('A'),

    /**
     * Existing order executed.
     */
    EXISTING_ORDER_EXECUTED_MESSAGE('E'),

    /**
     * Existing order canceled.
     */
    EXISTING_ORDER_CANCELED_MESSAGE('X'),

    /**
     * Previous execution broken.
     */
    PREVIOUS_EXECUTION_BROKEN_MESSAGE('B'),

    /**
     * Existing order replaced.
     */
    EXISTING_ORDER_REPLACED_MESSAGE('U'),

    /**
     * Existing order modified.
     */
    EXISTING_ORDER_MODIFIED_MESSAGE('M'),

    /**
     * Existing order cancelled (AIQ).
     */
    EXISTING_ORDER_CANCELLED_AIQ_MESSAGE('Y'),

    /**
     * Trade correction.
     */
    TRADE_CORRECTION_MESSAGE('C');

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
