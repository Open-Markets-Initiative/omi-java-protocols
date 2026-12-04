package omi.flyweights.cboe.edgaequities.lastsale.asciipitch.v1_2_4.enums;

/**
 * Sequenced Message Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Last Sale messages are sent when an order on the Cboe book is executed in whole or in part.
     */
    LAST_SALE_MESSAGE('L'),

    /**
     * The extended version of the Last Sale message accommodates larger prices.
     */
    LAST_SALE_EXTENDED_MESSAGE('5'),

    /**
     * The Trade Break message is sent whenever an execution on Cboe is broken. Trade breaks are rare and only affect applications that rely upon Cboe execution-based data.
     */
    TRADE_BREAK_MESSAGE('B');

    private static final SequencedMessageType[] BY_WIRE = new SequencedMessageType[256];

    static {
        for (SequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SequencedMessageType(char wire) {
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
    public static SequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
