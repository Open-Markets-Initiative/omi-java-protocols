package omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.enums;

import java.util.Optional;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Timestamp of seconds since midnight, used in combination with the nanoseconds timestamp of each message
     */
    TIME_STAMP_SECONDS_MESSAGE('T', "Timestamp of seconds since midnight, used in combination with the nanoseconds timestamp of each message"),

    /**
     * Sent as a result of trade events at the system, group and Orderbook level
     */
    SYSTEM_EVENT_MESSAGE('S', "Sent as a result of trade events at the system, group and Orderbook level"),

    /**
     * Shows the Quantity Tick (Category) of a Security
     */
    QUANTITY_TICK_SIZE_MESSAGE('M', "Shows the Quantity Tick (Category) of a Security"),

    /**
     * Shows the Price Tick (Category) of a Security
     */
    PRICE_TICK_SIZE_MESSAGE('L', "Shows the Price Tick (Category) of a Security"),

    /**
     * Provides the basic reference data for the active Orderbooks for a specific OBM partition
     */
    ORDERBOOK_DIRECTORY_MESSAGE('R', "Provides the basic reference data for the active Orderbooks for a specific OBM partition"),

    /**
     * Sent as a result of an Orderbook state or condition change
     */
    ORDERBOOK_TRADING_ACTION_MESSAGE('H', "Sent as a result of an Orderbook state or condition change"),

    /**
     * A new order has been accepted and added to the book; an Order Number and Quantity of zero carries the reference price
     */
    ADD_ORDER_MESSAGE('A', "A new order has been accepted and added to the book; an Order Number and Quantity of zero carries the reference price"),

    /**
     * Sent during non-automatic matching periods telling the users what would happen if the book was uncrossed now
     */
    INDICATIVE_PRICE_QUANTITY_MESSAGE('I', "Sent during non-automatic matching periods telling the users what would happen if the book was uncrossed now"),

    /**
     * The last message of the GLIMPSE snapshot
     */
    GLIMPSE_SNAPSHOT_MESSAGE('G', "The last message of the GLIMPSE snapshot");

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
            case 'T' -> Optional.of(TIME_STAMP_SECONDS_MESSAGE);
            case 'S' -> Optional.of(SYSTEM_EVENT_MESSAGE);
            case 'M' -> Optional.of(QUANTITY_TICK_SIZE_MESSAGE);
            case 'L' -> Optional.of(PRICE_TICK_SIZE_MESSAGE);
            case 'R' -> Optional.of(ORDERBOOK_DIRECTORY_MESSAGE);
            case 'H' -> Optional.of(ORDERBOOK_TRADING_ACTION_MESSAGE);
            case 'A' -> Optional.of(ADD_ORDER_MESSAGE);
            case 'I' -> Optional.of(INDICATIVE_PRICE_QUANTITY_MESSAGE);
            case 'G' -> Optional.of(GLIMPSE_SNAPSHOT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
