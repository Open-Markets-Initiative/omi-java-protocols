package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Protection Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ProtectionType {

    /**
     * Block all MPIDs for this MPID Group ID
     */
    BLOCK('B', "Block all MPIDs for this MPID Group ID"),

    /**
     * Block all MPIDs for this MPID Group ID and also mass-cancel all day orders for MPIDs in the group
     */
    BLOCK_AND_MASS_CANCEL('M', "Block all MPIDs for this MPID Group ID and also mass-cancel all day orders for MPIDs in the group"),

    /**
     * Warning Only
     */
    WARNING_ONLY('W', "Warning Only"),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "\u2018*\u2019 (asterisk) = downgraded for older version");

    private final char wire;

    private final String description;

    ProtectionType(char wire, String description) {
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
    public static Optional<ProtectionType> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BLOCK);
            case 'M' -> Optional.of(BLOCK_AND_MASS_CANCEL);
            case 'W' -> Optional.of(WARNING_ONLY);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
