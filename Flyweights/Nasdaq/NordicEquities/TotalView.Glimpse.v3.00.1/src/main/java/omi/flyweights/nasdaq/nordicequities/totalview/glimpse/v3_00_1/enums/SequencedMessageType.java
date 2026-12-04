package omi.flyweights.nasdaq.nordicequities.totalview.glimpse.v3_00_1.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Signals a market or data feed handler event
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Indicates the current trading status of a security
     */
    ORDER_BOOK_TRADING_ACTION_MESSAGE('H'),

    /**
     * Disseminated for all active order books at the start of each trading day
     */
    ORDER_BOOK_DIRECTORY_MESSAGE('R'),

    /**
     * An order added to the book without Mpid attribution
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * An order added to the book with Mpid attribution
     */
    ADD_ORDER_MPID_ATTRIBUTION_MESSAGE('F'),

    /**
     * Denotes the TotalView Itch sequence number to begin real time processing from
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
