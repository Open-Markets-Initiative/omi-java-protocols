package omi.flyweights.memx.memxoptions.memo.sbe.v1_6_a.enums;

/**
 * Code to identify reason for cancel rejection.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RejReason {

    /**
     * Other
     */
    OTHER(0),

    /**
     * MissingClOrdID
     */
    MISSING_CL_ORD_ID(1),

    /**
     * InvalidClOrdID
     */
    INVALID_CL_ORD_ID(2),

    /**
     * MissingLockoutID
     */
    MISSING_LOCKOUT_ID(3),

    /**
     * InvalidLockoutID
     */
    INVALID_LOCKOUT_ID(4),

    /**
     * UnknownLockoutID
     */
    UNKNOWN_LOCKOUT_ID(5),

    /**
     * NoLockoutsActive
     */
    NO_LOCKOUTS_ACTIVE(6),

    /**
     * NullValue
     */
    NULL_VALUE(65535);

    private static final RejReason[] VALUES = values();

    private final int wire;

    RejReason(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RejReason get(int wire) {
        for (RejReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
