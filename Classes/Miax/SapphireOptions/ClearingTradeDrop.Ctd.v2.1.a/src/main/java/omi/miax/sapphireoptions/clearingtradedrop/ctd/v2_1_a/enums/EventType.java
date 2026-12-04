package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Event Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventType {

    /**
     * Period Status Pulse Notification
     */
    PERIOD_STATUS_PULSE_NOTIFICATION('S', "Period Status Pulse Notification"),

    /**
     * Safeguard Trigger
     */
    SAFEGUARD_TRIGGER('T', "Safeguard Trigger"),

    /**
     * Reset Risk Metric
     */
    RESET_RISK_METRIC('R', "Reset Risk Metric"),

    /**
     * Warning Only
     */
    WARNING_ONLY('W', "Warning Only"),

    /**
     * Metric Deleted
     */
    METRIC_DELETED('D', "Metric Deleted"),

    /**
     * Metric Added
     */
    METRIC_ADDED('A', "Metric Added"),

    /**
     * Metric Paused
     */
    METRIC_PAUSED('P', "Metric Paused"),

    /**
     * Metric Un Paused
     */
    METRIC_UN_PAUSED('U', "Metric Un Paused"),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "\u2018*\u2019 (asterisk) = downgraded for older version");

    private final char wire;

    private final String description;

    EventType(char wire, String description) {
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
    public static Optional<EventType> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(PERIOD_STATUS_PULSE_NOTIFICATION);
            case 'T' -> Optional.of(SAFEGUARD_TRIGGER);
            case 'R' -> Optional.of(RESET_RISK_METRIC);
            case 'W' -> Optional.of(WARNING_ONLY);
            case 'D' -> Optional.of(METRIC_DELETED);
            case 'A' -> Optional.of(METRIC_ADDED);
            case 'P' -> Optional.of(METRIC_PAUSED);
            case 'U' -> Optional.of(METRIC_UN_PAUSED);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
