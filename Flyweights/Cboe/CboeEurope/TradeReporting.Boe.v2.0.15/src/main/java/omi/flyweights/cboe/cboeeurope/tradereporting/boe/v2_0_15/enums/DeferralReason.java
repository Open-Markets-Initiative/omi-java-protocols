package omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_15.enums;

/**
 * Defines the DeferralReason values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DeferralReason {

    /**
     * No Deferral Reason
     */
    NO_DEFERRAL_REASON('-'),

    /**
     * Deferral for Large In Scale (LRGS) (Bats to Participant only)
     */
    DEFERRAL_FOR_LARGE_IN_SCALE('6'),

    /**
     * Deferral for Illiquid Instrument (for RTS2 only) (ILQD)
     */
    DEFERRAL_FOR_ILLIQUID_INSTRUMENT('7'),

    /**
     * Deferral for Size Specific (for RTS2 only) (SIZE)
     */
    DEFERRAL_FOR_SIZE_SPECIFIC('8');

    private static final DeferralReason[] BY_WIRE = new DeferralReason[256];

    static {
        for (DeferralReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DeferralReason(char wire) {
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
    public static DeferralReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
