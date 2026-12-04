package omi.nasdaq.gemxoptions.quoting.sqf.v9_0.enums;

import java.util.Optional;

/**
 * S=System initiated, Q=Anti-Internalize
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PurgeReason {

    /**
     * User requested (Simple)
     */
    USER_REQUESTED_SIMPLE('U', "User requested (Simple)"),

    /**
     * System initiated (Simple)
     */
    SYSTEM_INITIATED('S', "System initiated (Simple)"),

    /**
     * Auto Killswitch initiated (All Instruments)
     */
    AUTO_KILLSWITCH('K', "Auto Killswitch initiated (All Instruments)"),

    /**
     * Manual Killswitch initiated (All Instruments)
     */
    MANUAL_KILLSWITCH('M', "Manual Killswitch initiated (All Instruments)"),

    /**
     * Purge On Disconnect (All instruments)
     */
    PURGE_ON_DISCONNECT('P', "Purge On Disconnect (All instruments)"),

    /**
     * User requested (Complex)
     */
    USER_REQUESTED_COMPLEX('u', "User requested (Complex)"),

    /**
     * System initiated (Complex)
     */
    SYSTEM_INITIATED_COMPLEX('s', "System initiated (Complex)"),

    /**
     * Anti-Internalize (Instrument Purge Notification)
     */
    ANTI_INTERNALIZE('Q', "Anti-Internalize (Instrument Purge Notification)");

    private final char wire;

    private final String description;

    PurgeReason(char wire, String description) {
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
    public static Optional<PurgeReason> fromWire(char wire) {
        return switch (wire) {
            case 'U' -> Optional.of(USER_REQUESTED_SIMPLE);
            case 'S' -> Optional.of(SYSTEM_INITIATED);
            case 'K' -> Optional.of(AUTO_KILLSWITCH);
            case 'M' -> Optional.of(MANUAL_KILLSWITCH);
            case 'P' -> Optional.of(PURGE_ON_DISCONNECT);
            case 'u' -> Optional.of(USER_REQUESTED_COMPLEX);
            case 's' -> Optional.of(SYSTEM_INITIATED_COMPLEX);
            case 'Q' -> Optional.of(ANTI_INTERNALIZE);
            default -> Optional.empty();
        };
    }
}
