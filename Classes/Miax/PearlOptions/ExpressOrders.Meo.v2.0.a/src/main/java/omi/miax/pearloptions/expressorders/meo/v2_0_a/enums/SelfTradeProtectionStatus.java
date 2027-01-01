package omi.miax.pearloptions.expressorders.meo.v2_0_a.enums;

import java.util.Optional;

/**
 * Self-trade protection status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SelfTradeProtectionStatus {

    /**
     * Settings Applied Successfully
     */
    SETTINGS_APPLIED_SUCCESSFULLY(' ', "Settings Applied Successfully"),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M', "Unknown Mpid"),

    /**
     * Invalid For Mm Mpid
     */
    INVALID_FOR_MM_MPID('E', "Invalid For Mm Mpid"),

    /**
     * Invalid Action
     */
    INVALID_ACTION('A', "Invalid Action"),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z', "Undefined Error"),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*', "Downgraded From Older Version");

    private final char wire;

    private final String description;

    SelfTradeProtectionStatus(char wire, String description) {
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
    public static Optional<SelfTradeProtectionStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(SETTINGS_APPLIED_SUCCESSFULLY);
            case 'M' -> Optional.of(UNKNOWN_MPID);
            case 'E' -> Optional.of(INVALID_FOR_MM_MPID);
            case 'A' -> Optional.of(INVALID_ACTION);
            case 'Z' -> Optional.of(UNDEFINED_ERROR);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
