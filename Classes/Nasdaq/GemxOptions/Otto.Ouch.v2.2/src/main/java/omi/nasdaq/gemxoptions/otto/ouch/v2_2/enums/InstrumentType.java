package omi.nasdaq.gemxoptions.otto.ouch.v2_2.enums;

import java.util.Optional;

/**
 * Scope of the deletion request: FirmID/ProductID/InstrumentType (requires ProductID). InstrumentID must be set to 0.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentType {

    /**
     * All
     */
    ALL('A', "All"),

    /**
     * Simple Instrument
     */
    SIMPLE_INSTRUMENT('O', "Simple Instrument"),

    /**
     * Standard Combination
     */
    STANDARD_COMBINATION('C', "Standard Combination"),

    /**
     * Stock Combination
     */
    STOCK_COMBINATION('S', "Stock Combination");

    private final char wire;

    private final String description;

    InstrumentType(char wire, String description) {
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
    public static Optional<InstrumentType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ALL);
            case 'O' -> Optional.of(SIMPLE_INSTRUMENT);
            case 'C' -> Optional.of(STANDARD_COMBINATION);
            case 'S' -> Optional.of(STOCK_COMBINATION);
            default -> Optional.empty();
        };
    }
}
