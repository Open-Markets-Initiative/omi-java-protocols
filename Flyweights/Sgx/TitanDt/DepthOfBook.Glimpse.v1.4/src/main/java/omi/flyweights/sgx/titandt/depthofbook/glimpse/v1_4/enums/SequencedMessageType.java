package omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Sent every second for which at least one Itch message is generated
     */
    SECONDS_MESSAGE('T'),

    /**
     * Disseminated at the start of each trading day for all active instruments
     */
    ORDER_BOOK_DIRECTORY_MESSAGE('R'),

    /**
     * Specialized directory message used when Combination Order Books are traded
     */
    COMBINATION_ORDER_BOOK_DIRECTORY_MESSAGE('M'),

    /**
     * Contains information on a tick size for a price range
     */
    TICK_SIZE_TABLE_ENTRY_MESSAGE('L'),

    /**
     * Relays information on state changes
     */
    ORDER_BOOK_STATE_MESSAGE('O'),

    /**
     * A new order has been accepted and added to the displayable book
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * Returns the Itch sequence number to be used when connecting to the Itch feed
     */
    END_OF_SNAPSHOT_MESSAGE('G');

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
