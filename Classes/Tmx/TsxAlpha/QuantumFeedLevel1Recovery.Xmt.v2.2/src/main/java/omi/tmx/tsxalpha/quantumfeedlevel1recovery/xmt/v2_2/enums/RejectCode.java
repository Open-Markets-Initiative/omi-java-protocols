package omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.enums;

import java.util.Optional;

/**
 * Code for rejection.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RejectCode {

    /**
     * Information.
     */
    INFORMATION((short) 0, "Information."),

    /**
     * Warning.
     */
    WARNING((short) 1, "Warning."),

    /**
     * Critical.
     */
    CRITICAL((short) 2, "Critical."),

    /**
     * Fatal.
     */
    FATAL((short) 3, "Fatal.");

    private final short wire;

    private final String description;

    RejectCode(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<RejectCode> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(INFORMATION);
            case 1 -> Optional.of(WARNING);
            case 2 -> Optional.of(CRITICAL);
            case 3 -> Optional.of(FATAL);
            default -> Optional.empty();
        };
    }
}
