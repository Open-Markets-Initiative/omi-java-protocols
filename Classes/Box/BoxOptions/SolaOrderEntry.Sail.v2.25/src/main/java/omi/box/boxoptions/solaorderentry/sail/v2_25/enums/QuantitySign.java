package omi.box.boxoptions.solaorderentry.sail.v2_25.enums;

import java.util.Optional;

/**
 * For a quote or an order update, it identifies how to handle the quantity: "+": Add the incoming quantity to the booked quantity "-": Subtract the incoming quantity from the booked quantity "=": Replace the booked quantity with the incoming quantity Participants are able to modify the quantity of an order by specifying the quantity variation from the original value (+, - signs) instead of being limited to specifying only the remaining quantity.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuantitySign {

    /**
     * Add The Incoming Quantity To The Booked Quantity
     */
    ADD_THE_INCOMING_QUANTITY_TO_THE_BOOKED_QUANTITY('+', "Add The Incoming Quantity To The Booked Quantity"),

    /**
     * Subtract The Incoming Quantity From The Booked Quantity
     */
    SUBTRACT_THE_INCOMING_QUANTITY_FROM_THE_BOOKED_QUANTITY('-', "Subtract The Incoming Quantity From The Booked Quantity"),

    /**
     * Replace The Booked Quantity With The Incoming Quantity
     */
    REPLACE_THE_BOOKED_QUANTITY_WITH_THE_INCOMING_QUANTITY('=', "Replace The Booked Quantity With The Incoming Quantity");

    private final char wire;

    private final String description;

    QuantitySign(char wire, String description) {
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
    public static Optional<QuantitySign> fromWire(char wire) {
        return switch (wire) {
            case '+' -> Optional.of(ADD_THE_INCOMING_QUANTITY_TO_THE_BOOKED_QUANTITY);
            case '-' -> Optional.of(SUBTRACT_THE_INCOMING_QUANTITY_FROM_THE_BOOKED_QUANTITY);
            case '=' -> Optional.of(REPLACE_THE_BOOKED_QUANTITY_WITH_THE_INCOMING_QUANTITY);
            default -> Optional.empty();
        };
    }
}
