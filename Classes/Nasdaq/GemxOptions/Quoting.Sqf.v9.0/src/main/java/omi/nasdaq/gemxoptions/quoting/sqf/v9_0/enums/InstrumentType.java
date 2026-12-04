package omi.nasdaq.gemxoptions.quoting.sqf.v9_0.enums;

import java.util.Optional;

/**
 * S=Simple Instruments, C=Complex Instruments
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentType {

    /**
     * Simple Instruments
     */
    SIMPLE_INSTRUMENTS('S', "Simple Instruments"),

    /**
     * Complex Instruments
     */
    COMPLEX_INSTRUMENTS('C', "Complex Instruments"),

    /**
     * Simple Instrument (Underlying Purge and Market Reentry requests)
     */
    SIMPLE_INSTRUMENT('O', "Simple Instrument (Underlying Purge and Market Reentry requests)");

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
            case 'S' -> Optional.of(SIMPLE_INSTRUMENTS);
            case 'C' -> Optional.of(COMPLEX_INSTRUMENTS);
            case 'O' -> Optional.of(SIMPLE_INSTRUMENT);
            default -> Optional.empty();
        };
    }
}
