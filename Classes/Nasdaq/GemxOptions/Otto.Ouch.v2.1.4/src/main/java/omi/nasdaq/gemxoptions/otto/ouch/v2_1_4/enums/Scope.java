package omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums;

import java.util.Optional;

/**
 * Scope of the deletion request: specified FirmID/ProductID/InstrumentType (requires ProductID). InstrumentID must be set to 0. for the specified FirmID/InstrumentID (requires InstrumentID). ProductID must be set to 0. specified FirmID/InstrumentType. ProductId and InstrumentId must be set to zero(0).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Scope {

    /**
     * Product - Cancel all open orders for the
     */
    PRODUCT_CANCEL_ALL_OPEN_ORDERS_FOR_THE('P', "Product - Cancel all open orders for the"),

    /**
     * Instrument - Cancel all the open orders
     */
    INSTRUMENT_CANCEL_ALL_THE_OPEN_ORDERS('I', "Instrument - Cancel all the open orders"),

    /**
     * Firm - Cancel all open orders for the
     */
    FIRM_CANCEL_ALL_OPEN_ORDERS_FOR_THE('F', "Firm - Cancel all open orders for the");

    private final char wire;

    private final String description;

    Scope(char wire, String description) {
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
    public static Optional<Scope> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(PRODUCT_CANCEL_ALL_OPEN_ORDERS_FOR_THE);
            case 'I' -> Optional.of(INSTRUMENT_CANCEL_ALL_THE_OPEN_ORDERS);
            case 'F' -> Optional.of(FIRM_CANCEL_ALL_OPEN_ORDERS_FOR_THE);
            default -> Optional.empty();
        };
    }
}
