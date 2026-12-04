package omi.nasdaq.nordicequities.totalview.glimpse.v3_00_1.enums;

import java.util.Optional;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Signals a market or data feed handler event
     */
    SYSTEM_EVENT_MESSAGE('S', "Signals a market or data feed handler event"),

    /**
     * Indicates the current trading status of a security
     */
    ORDER_BOOK_TRADING_ACTION_MESSAGE('H', "Indicates the current trading status of a security"),

    /**
     * Disseminated for all active order books at the start of each trading day
     */
    ORDER_BOOK_DIRECTORY_MESSAGE('R', "Disseminated for all active order books at the start of each trading day"),

    /**
     * An order added to the book without Mpid attribution
     */
    ADD_ORDER_MESSAGE('A', "An order added to the book without Mpid attribution"),

    /**
     * An order added to the book with Mpid attribution
     */
    ADD_ORDER_MPID_ATTRIBUTION_MESSAGE('F', "An order added to the book with Mpid attribution"),

    /**
     * Denotes the TotalView Itch sequence number to begin real time processing from
     */
    END_OF_SNAPSHOT_MESSAGE('G', "Denotes the TotalView Itch sequence number to begin real time processing from");

    private final char wire;

    private final String description;

    SequencedMessageType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<SequencedMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(SYSTEM_EVENT_MESSAGE);
            case 'H' -> Optional.of(ORDER_BOOK_TRADING_ACTION_MESSAGE);
            case 'R' -> Optional.of(ORDER_BOOK_DIRECTORY_MESSAGE);
            case 'A' -> Optional.of(ADD_ORDER_MESSAGE);
            case 'F' -> Optional.of(ADD_ORDER_MPID_ATTRIBUTION_MESSAGE);
            case 'G' -> Optional.of(END_OF_SNAPSHOT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
