package omi.gpw.bondspot.orderbook.xdp.v6_8.enums;

import java.util.Optional;

/**
 * This field identifies the type of operation on order book
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ActionType {

    /**
     * New Order
     */
    NEW_ORDER('A', "New Order"),

    /**
     * Modification Of Existing Order Case Of Partial Fill
     */
    MODIFICATION_OF_EXISTING_ORDER_CASE_OF_PARTIAL_FILL('M', "Modification Of Existing Order Case Of Partial Fill"),

    /**
     * Deletion Of Order Identified By Order Id
     */
    DELETION_OF_ORDER_IDENTIFIED_BY_ORDER_ID('D', "Deletion Of Order Identified By Order Id"),

    /**
     * Deletion All Orders For One Instrument At The Start Of The Day Before The Order Book Retransmission
     */
    DELETION_ALL_ORDERS_FOR_ONE_INSTRUMENT_AT_THE_START_OF_THE_DAY_BEFORE_THE_ORDER_BOOK_RETRANSMISSION('F', "Deletion All Orders For One Instrument At The Start Of The Day Before The Order Book Retransmission"),

    /**
     * Retransmission Of All Orders For The Given Instrument
     */
    RETRANSMISSION_OF_ALL_ORDERS_FOR_THE_GIVEN_INSTRUMENT('Y', "Retransmission Of All Orders For The Given Instrument");

    private final char wire;

    private final String description;

    ActionType(char wire, String description) {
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
    public static Optional<ActionType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(NEW_ORDER);
            case 'M' -> Optional.of(MODIFICATION_OF_EXISTING_ORDER_CASE_OF_PARTIAL_FILL);
            case 'D' -> Optional.of(DELETION_OF_ORDER_IDENTIFIED_BY_ORDER_ID);
            case 'F' -> Optional.of(DELETION_ALL_ORDERS_FOR_ONE_INSTRUMENT_AT_THE_START_OF_THE_DAY_BEFORE_THE_ORDER_BOOK_RETRANSMISSION);
            case 'Y' -> Optional.of(RETRANSMISSION_OF_ALL_ORDERS_FOR_THE_GIVEN_INSTRUMENT);
            default -> Optional.empty();
        };
    }
}
