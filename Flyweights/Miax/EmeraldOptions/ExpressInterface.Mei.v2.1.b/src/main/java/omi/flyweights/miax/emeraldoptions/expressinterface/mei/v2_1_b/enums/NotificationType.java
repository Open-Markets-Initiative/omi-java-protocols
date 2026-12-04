package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums;

/**
 * Notification Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NotificationType {

    /**
     * ARM2 Underlying Level protection Triggered / ARM2 Firm Level protection Triggered
     */
    ARM_2_UNDERLYING_LEVEL_PROTECTION_TRIGGERED('T'),

    /**
     * ARM2 Underlying Level protection Reset / ARM2 Firm Level protection Reset
     */
    ARM_2_UNDERLYING_LEVEL_PROTECTION_RESET('R'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final NotificationType[] BY_WIRE = new NotificationType[256];

    static {
        for (NotificationType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NotificationType(char wire) {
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
    public static NotificationType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
