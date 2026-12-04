package omi.bmv.bmvmarketdata.product18.intra.v1_1.enums;

import java.util.Optional;

/**
 * A-Addition B-Deletion (Document label: Status)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum VirtualTradesStatus {

    /**
     * Addition
     */
    ADDITION('A', "Addition"),

    /**
     * Deletion
     */
    DELETION('B', "Deletion");

    private final char wire;

    private final String description;

    VirtualTradesStatus(char wire, String description) {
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
    public static Optional<VirtualTradesStatus> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ADDITION);
            case 'B' -> Optional.of(DELETION);
            default -> Optional.empty();
        };
    }
}
