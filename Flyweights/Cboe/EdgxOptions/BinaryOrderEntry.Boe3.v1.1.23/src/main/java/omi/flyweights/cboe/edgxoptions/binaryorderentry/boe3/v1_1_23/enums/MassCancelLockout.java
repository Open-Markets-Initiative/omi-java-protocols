package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.enums;

/**
 * Reports the status of the mass cancel lockout
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassCancelLockout {

    /**
     * Lockout
     */
    LOCKOUT('Y'),

    /**
     * No Lockout
     */
    NO_LOCKOUT('N');

    private static final MassCancelLockout[] BY_WIRE = new MassCancelLockout[256];

    static {
        for (MassCancelLockout value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MassCancelLockout(char wire) {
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
    public static MassCancelLockout get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
