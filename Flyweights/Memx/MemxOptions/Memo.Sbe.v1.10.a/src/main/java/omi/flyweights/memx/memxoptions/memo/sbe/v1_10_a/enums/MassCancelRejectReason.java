package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * Reason code for order rejection.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelRejectReason {

    /**
     * Other
     */
    OTHER(0),

    /**
     * DuplicateClOrdID
     */
    DUPLICATE_CL_ORD_ID(1),

    /**
     * MissingClOrdID
     */
    MISSING_CL_ORD_ID(2),

    /**
     * InvalidClOrdID
     */
    INVALID_CL_ORD_ID(3),

    /**
     * MissingEFID
     */
    MISSING_EFID(4),

    /**
     * InvalidEFID
     */
    INVALID_EFID(5),

    /**
     * MissingUnderlyingOrSeries
     */
    MISSING_UNDERLYING_OR_SERIES(6),

    /**
     * InvalidUnderlyingOrSeries
     */
    INVALID_UNDERLYING_OR_SERIES(7),

    /**
     * MissingUnderlier
     */
    MISSING_UNDERLIER(8),

    /**
     * InvalidUnderlier
     */
    INVALID_UNDERLIER(9),

    /**
     * MissingOptionsSecurityID
     */
    MISSING_OPTIONS_SECURITY_ID(10),

    /**
     * InvalidOptionsSecurityID
     */
    INVALID_OPTIONS_SECURITY_ID(11),

    /**
     * MissingCancelGroupID
     */
    MISSING_CANCEL_GROUP_ID(12),

    /**
     * InvalidCancelGroupID
     */
    INVALID_CANCEL_GROUP_ID(13),

    /**
     * MissingMassCancelInst
     */
    MISSING_MASS_CANCEL_INST(14),

    /**
     * InvalidMassCancelInst
     */
    INVALID_MASS_CANCEL_INST(15),

    /**
     * MassCancelInProgress
     */
    MASS_CANCEL_IN_PROGRESS(17),

    /**
     * MissingSendingTime
     */
    MISSING_SENDING_TIME(18),

    /**
     * InvalidSendingTime
     */
    INVALID_SENDING_TIME(19),

    /**
     * InvalidOptionsSecurityIDForUnderlier
     */
    INVALID_OPTIONS_SECURITY_ID_FOR_UNDERLIER(20),

    /**
     * NullValue
     */
    NULL_VALUE(65535);

    private static final MassCancelRejectReason[] VALUES = values();

    private final int wire;

    MassCancelRejectReason(int wire) {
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
    public static MassCancelRejectReason get(int wire) {
        for (MassCancelRejectReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
