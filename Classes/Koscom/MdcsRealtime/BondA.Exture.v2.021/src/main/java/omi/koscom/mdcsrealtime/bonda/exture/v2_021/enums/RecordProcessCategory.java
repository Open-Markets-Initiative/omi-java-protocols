package omi.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

import java.util.Optional;

/**
 * Record Process Category D:delete I:Insert O:old U:update
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RecordProcessCategory {

    /**
     * Delete
     */
    DELETE('D', "Delete"),

    /**
     * Insert
     */
    INSERT('I', "Insert"),

    /**
     * Old
     */
    OLD('O', "Old"),

    /**
     * Update
     */
    UPDATE('U', "Update");

    private final char wire;

    private final String description;

    RecordProcessCategory(char wire, String description) {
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
    public static Optional<RecordProcessCategory> fromWire(char wire) {
        return switch (wire) {
            case 'D' -> Optional.of(DELETE);
            case 'I' -> Optional.of(INSERT);
            case 'O' -> Optional.of(OLD);
            case 'U' -> Optional.of(UPDATE);
            default -> Optional.empty();
        };
    }
}
