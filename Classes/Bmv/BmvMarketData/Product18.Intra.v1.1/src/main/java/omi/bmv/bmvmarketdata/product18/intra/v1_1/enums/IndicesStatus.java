package omi.bmv.bmvmarketdata.product18.intra.v1_1.enums;

import java.util.Optional;

/**
 * See Indices Status Catalog on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IndicesStatus {

    /**
     * Previous
     */
    PREVIOUS('A', "Previous"),

    /**
     * Preliminary
     */
    PRELIMINARY('P', "Preliminary"),

    /**
     * Preliminary Figures
     */
    PRELIMINARY_FIGURES('C', "Preliminary Figures"),

    /**
     * Final
     */
    FINAL('D', "Final");

    private final char wire;

    private final String description;

    IndicesStatus(char wire, String description) {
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
    public static Optional<IndicesStatus> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(PREVIOUS);
            case 'P' -> Optional.of(PRELIMINARY);
            case 'C' -> Optional.of(PRELIMINARY_FIGURES);
            case 'D' -> Optional.of(FINAL);
            default -> Optional.empty();
        };
    }
}
