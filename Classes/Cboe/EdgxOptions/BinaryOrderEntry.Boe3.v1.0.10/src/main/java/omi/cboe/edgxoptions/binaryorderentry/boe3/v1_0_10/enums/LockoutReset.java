package omi.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums;

import java.util.Optional;

/**
 * One lockout to reset; codes may be combined, in any order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LockoutReset {

    /**
     * Risk Root level risk/lockout reset, with counter reset
     */
    RISK_ROOT('S', "Risk Root level risk/lockout reset, with counter reset"),

    /**
     * EFID level risk/lockout reset, with counter reset
     */
    EFID('F', "EFID level risk/lockout reset, with counter reset"),

    /**
     * CustomGroupID lockout reset, with counter reset
     */
    CUSTOM_GROUP_ID('C', "CustomGroupID lockout reset, with counter reset"),

    /**
     * EFID Group level risk/lockout reset, with counter reset
     */
    EFID_GROUP('G', "EFID Group level risk/lockout reset, with counter reset"),

    /**
     * Risk Root-level self-imposed lockout reset, without counter reset
     */
    RISK_ROOT_SELF_IMPOSED('T', "Risk Root-level self-imposed lockout reset, without counter reset"),

    /**
     * EFID self-imposed lockout reset, without counter reset
     */
    EFID_SELF_IMPOSED('E', "EFID self-imposed lockout reset, without counter reset");

    private final char wire;

    private final String description;

    LockoutReset(char wire, String description) {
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
    public static Optional<LockoutReset> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(RISK_ROOT);
            case 'F' -> Optional.of(EFID);
            case 'C' -> Optional.of(CUSTOM_GROUP_ID);
            case 'G' -> Optional.of(EFID_GROUP);
            case 'T' -> Optional.of(RISK_ROOT_SELF_IMPOSED);
            case 'E' -> Optional.of(EFID_SELF_IMPOSED);
            default -> Optional.empty();
        };
    }
}
