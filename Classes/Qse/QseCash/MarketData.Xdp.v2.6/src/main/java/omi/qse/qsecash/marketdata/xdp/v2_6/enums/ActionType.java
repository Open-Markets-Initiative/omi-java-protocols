package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * This field identifies why the volume (size) at the (current order) price was modified
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ActionType {

    /**
     * New Order
     */
    NEW_ORDER('A', "New Order"),

    /**
     * Deletion Of Order Identified By Order Id
     */
    DELETION_OF_ORDER_IDENTIFIED_BY_ORDER_ID('D', "Deletion Of Order Identified By Order Id"),

    /**
     * Deletion Of Order Identified By Order Id And All Preceding Orders
     */
    DELETION_OF_ORDER_IDENTIFIED_BY_ORDER_ID_AND_ALL_PRECEDING_ORDERS('P', "Deletion Of Order Identified By Order Id And All Preceding Orders"),

    /**
     * Deletion Of All Orders For The Given Instrument Depending On The
     */
    DELETION_OF_ALL_ORDERS_FOR_THE_GIVEN_INSTRUMENT_DEPENDING_ON_THE('F', "Deletion Of All Orders For The Given Instrument Depending On The"),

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
            case 'D' -> Optional.of(DELETION_OF_ORDER_IDENTIFIED_BY_ORDER_ID);
            case 'P' -> Optional.of(DELETION_OF_ORDER_IDENTIFIED_BY_ORDER_ID_AND_ALL_PRECEDING_ORDERS);
            case 'F' -> Optional.of(DELETION_OF_ALL_ORDERS_FOR_THE_GIVEN_INSTRUMENT_DEPENDING_ON_THE);
            case 'Y' -> Optional.of(RETRANSMISSION_OF_ALL_ORDERS_FOR_THE_GIVEN_INSTRUMENT);
            default -> Optional.empty();
        };
    }
}
