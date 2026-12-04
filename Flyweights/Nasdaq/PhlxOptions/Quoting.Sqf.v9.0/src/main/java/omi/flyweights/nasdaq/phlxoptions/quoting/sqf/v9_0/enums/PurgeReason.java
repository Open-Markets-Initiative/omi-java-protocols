package omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.enums;

/**
 * S=System initiated, Q=Anti-Internalize
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PurgeReason {

    /**
     * User requested (Simple)
     */
    USER_REQUESTED_SIMPLE('U'),

    /**
     * System initiated (Simple)
     */
    SYSTEM_INITIATED('S'),

    /**
     * Auto Killswitch initiated (All Instruments)
     */
    AUTO_KILLSWITCH('K'),

    /**
     * Manual Killswitch initiated (All Instruments)
     */
    MANUAL_KILLSWITCH('M'),

    /**
     * Purge On Disconnect (All instruments)
     */
    PURGE_ON_DISCONNECT('P'),

    /**
     * User requested (Complex)
     */
    USER_REQUESTED_COMPLEX('u'),

    /**
     * System initiated (Complex)
     */
    SYSTEM_INITIATED_COMPLEX('s'),

    /**
     * Anti-Internalize (Instrument Purge Notification)
     */
    ANTI_INTERNALIZE('Q');

    private static final PurgeReason[] BY_WIRE = new PurgeReason[256];

    static {
        for (PurgeReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PurgeReason(char wire) {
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
    public static PurgeReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
