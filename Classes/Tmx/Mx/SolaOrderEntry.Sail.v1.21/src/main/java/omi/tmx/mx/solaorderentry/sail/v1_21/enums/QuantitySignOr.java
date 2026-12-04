package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * For an order or quote update, it identifies how to handle the quantity: ‘+’ adds the incoming quantity to the booked quantity ‘-’ subtracts the incoming quantity from the booked quantity ‘=’ replaces the booked quantity with the incoming quantity
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuantitySignOr {

    /**
     * Adds The Incoming Quantity To The Booked Quantity
     */
    ADDS_THE_INCOMING_QUANTITY_TO_THE_BOOKED_QUANTITY('+', "Adds The Incoming Quantity To The Booked Quantity"),

    /**
     * Subtracts The Incoming Quantity From The Booked Quantity
     */
    SUBTRACTS_THE_INCOMING_QUANTITY_FROM_THE_BOOKED_QUANTITY('-', "Subtracts The Incoming Quantity From The Booked Quantity"),

    /**
     * Replaces The Booked Quantity With The Incoming Quantity
     */
    REPLACES_THE_BOOKED_QUANTITY_WITH_THE_INCOMING_QUANTITY('=', "Replaces The Booked Quantity With The Incoming Quantity");

    private final char wire;

    private final String description;

    QuantitySignOr(char wire, String description) {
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
    public static Optional<QuantitySignOr> fromWire(char wire) {
        return switch (wire) {
            case '+' -> Optional.of(ADDS_THE_INCOMING_QUANTITY_TO_THE_BOOKED_QUANTITY);
            case '-' -> Optional.of(SUBTRACTS_THE_INCOMING_QUANTITY_FROM_THE_BOOKED_QUANTITY);
            case '=' -> Optional.of(REPLACES_THE_BOOKED_QUANTITY_WITH_THE_INCOMING_QUANTITY);
            default -> Optional.empty();
        };
    }
}
