package omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.enums;

import java.util.Optional;

/**
 * Status of the gateway session
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UserSessionStatus {

    /**
     * Permission to open read/write streams
     */
    ACTIVE((short) 1, "Permission to open read/write streams"),

    /**
     * Permission to open read-only streams
     */
    INACTIVE((short) 2, "Permission to open read-only streams"),

    /**
     * Prospect status with read-only access
     */
    PROSPECT((short) 3, "Prospect status with read-only access");

    private final short wire;

    private final String description;

    UserSessionStatus(short wire, String description) {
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
    public static Optional<UserSessionStatus> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(ACTIVE);
            case 2 -> Optional.of(INACTIVE);
            case 3 -> Optional.of(PROSPECT);
            default -> Optional.empty();
        };
    }
}
