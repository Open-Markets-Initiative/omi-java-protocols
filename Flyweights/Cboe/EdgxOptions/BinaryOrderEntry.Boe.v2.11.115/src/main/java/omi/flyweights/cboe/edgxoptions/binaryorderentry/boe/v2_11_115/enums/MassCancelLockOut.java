package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Reported back with the following possible values. Y = Lockout N = No Lockout This field corresponds to Lockout (7697) in Cboe FIX.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassCancelLockOut {

    /**
     * Lockout
     */
    LOCKOUT('Y'),

    /**
     * No Lockout This field corresponds to Lockout (7697) in Cboe FIX.
     */
    NO_LOCKOUT('N');

    private static final MassCancelLockOut[] BY_WIRE = new MassCancelLockOut[256];

    static {
        for (MassCancelLockOut value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MassCancelLockOut(char wire) {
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
    public static MassCancelLockOut get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
