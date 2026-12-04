package omi.miax.miaxoptions.mpf.mach.v1_1.enums;

import java.util.Optional;

/**
 * Identifies the data set the firm is requesting a refresh of.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RefreshMessageType {

    /**
     * Symbol Definition Refresh
     */
    SYMBOL_DEFINITION_REFRESH('s', "Symbol Definition Refresh"),

    /**
     * Index Update Refresh
     */
    INDEX_UPDATE_REFRESH('I', "Index Update Refresh"),

    /**
     * Synthetic Future Values
     */
    SYNTHETIC_FUTURE_VALUES('Z', "Synthetic Future Values");

    private final char wire;

    private final String description;

    RefreshMessageType(char wire, String description) {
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
    public static Optional<RefreshMessageType> fromWire(char wire) {
        return switch (wire) {
            case 's' -> Optional.of(SYMBOL_DEFINITION_REFRESH);
            case 'I' -> Optional.of(INDEX_UPDATE_REFRESH);
            case 'Z' -> Optional.of(SYNTHETIC_FUTURE_VALUES);
            default -> Optional.empty();
        };
    }
}
