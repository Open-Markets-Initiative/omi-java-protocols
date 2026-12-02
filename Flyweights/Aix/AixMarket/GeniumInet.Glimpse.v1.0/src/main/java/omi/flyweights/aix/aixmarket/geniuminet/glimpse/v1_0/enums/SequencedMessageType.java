package omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * This message is sent every second for which at least one message is being generated.
     */
    SECONDS_MESSAGE('T'),

    /**
     * Order book directory messages are disseminated for all active securities, including halted securities, in the AIX Trading system.
     */
    ORDER_BOOK_DIRECTORY_MESSAGE('R'),

    /**
     * This message contains information on a tick size for a price range.
     */
    TICK_SIZE_TABLE_ENTRY_MESSAGE('L'),

    /**
     * A Short Sell Status Message indicates the short sell rules of an order book.
     */
    SHORT_SELL_STATUS_MESSAGE('V'),

    /**
     * The Order book state message relays information on state changes.
     */
    ORDER_BOOK_STATE_MESSAGE('O'),

    /**
     * An Add Order Message indicates that a new order has been accepted by the AIX Trading system and was added to the displayable book.
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * The end of snapshot message returns the current ITCH sequence number to be used when connecting to the ITCH feed.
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
