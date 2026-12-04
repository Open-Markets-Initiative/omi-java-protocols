package omi.miax.emeraldoptions.expressinterface.mei.v2_2_d.enums;

import java.util.Optional;

/**
 * Notification Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NotificationType {

    /**
     * ARM2 Underlying Level protection Triggered / ARM2 Firm Level protection Triggered
     */
    ARM_2_UNDERLYING_LEVEL_PROTECTION_TRIGGERED('T', "ARM2 Underlying Level protection Triggered / ARM2 Firm Level protection Triggered"),

    /**
     * ARM2 Underlying Level protection Reset / ARM2 Firm Level protection Reset
     */
    ARM_2_UNDERLYING_LEVEL_PROTECTION_RESET('R', "ARM2 Underlying Level protection Reset / ARM2 Firm Level protection Reset"),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*', "Downgraded From Older Version");

    private final char wire;

    private final String description;

    NotificationType(char wire, String description) {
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
    public static Optional<NotificationType> fromWire(char wire) {
        return switch (wire) {
            case 'T' -> Optional.of(ARM_2_UNDERLYING_LEVEL_PROTECTION_TRIGGERED);
            case 'R' -> Optional.of(ARM_2_UNDERLYING_LEVEL_PROTECTION_RESET);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
