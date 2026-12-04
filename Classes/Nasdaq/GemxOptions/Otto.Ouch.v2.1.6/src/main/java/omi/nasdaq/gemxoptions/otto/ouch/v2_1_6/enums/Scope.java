package omi.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums;

import java.util.Optional;

/**
 * Scope of the deletion request: InstrumentType (requires ProductID). InstrumentID must be set to 0. InstrumentID (requires InstrumentID). ProductID must be set to 0. ProductId and InstrumentId must be set to zero(0).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Scope {

    /**
     * Cancel all open orders for the specified Product
     */
    PRODUCT('P', "Cancel all open orders for the specified Product"),

    /**
     * Cancel all the open orders for the specified Instrument
     */
    INSTRUMENT('I', "Cancel all the open orders for the specified Instrument"),

    /**
     * Cancel all open orders for the specified Firm
     */
    FIRM('F', "Cancel all open orders for the specified Firm");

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
            case 'P' -> Optional.of(PRODUCT);
            case 'I' -> Optional.of(INSTRUMENT);
            case 'F' -> Optional.of(FIRM);
            default -> Optional.empty();
        };
    }
}
