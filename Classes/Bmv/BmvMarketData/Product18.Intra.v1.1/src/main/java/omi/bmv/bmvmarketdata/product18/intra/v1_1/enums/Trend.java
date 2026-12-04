package omi.bmv.bmvmarketdata.product18.intra.v1_1.enums;

import java.util.Optional;

/**
 * See Trend Catalog on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Trend {

    /**
     * Increase
     */
    INCREASE('A', "Increase"),

    /**
     * Decrease
     */
    DECREASE('B', "Decrease"),

    /**
     * Without Change
     */
    WITHOUT_CHANGE('S', "Without Change"),

    /**
     * Without Operation
     */
    WITHOUT_OPERATION(' ', "Without Operation");

    private final char wire;

    private final String description;

    Trend(char wire, String description) {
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
    public static Optional<Trend> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(INCREASE);
            case 'B' -> Optional.of(DECREASE);
            case 'S' -> Optional.of(WITHOUT_CHANGE);
            case ' ' -> Optional.of(WITHOUT_OPERATION);
            default -> Optional.empty();
        };
    }
}
