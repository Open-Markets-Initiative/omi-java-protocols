package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

/**
 * Event Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventType {

    /**
     * Period Status Pulse Notification
     */
    PERIOD_STATUS_PULSE_NOTIFICATION('S'),

    /**
     * Safeguard Trigger
     */
    SAFEGUARD_TRIGGER('T'),

    /**
     * Reset Risk Metric
     */
    RESET_RISK_METRIC('R'),

    /**
     * Warning Only
     */
    WARNING_ONLY('W'),

    /**
     * Metric Deleted
     */
    METRIC_DELETED('D'),

    /**
     * Metric Added
     */
    METRIC_ADDED('A'),

    /**
     * Metric Paused
     */
    METRIC_PAUSED('P'),

    /**
     * Metric Un Paused
     */
    METRIC_UN_PAUSED('U'),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*');

    private static final EventType[] BY_WIRE = new EventType[256];

    static {
        for (EventType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EventType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static EventType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
