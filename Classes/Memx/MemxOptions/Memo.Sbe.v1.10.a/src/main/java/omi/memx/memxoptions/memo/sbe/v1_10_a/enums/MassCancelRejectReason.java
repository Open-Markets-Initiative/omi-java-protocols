package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * Reason code for order rejection.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelRejectReason {

    /**
     * Other
     */
    OTHER(0, "Other"),

    /**
     * DuplicateClOrdID
     */
    DUPLICATE_CL_ORD_ID(1, "DuplicateClOrdID"),

    /**
     * MissingClOrdID
     */
    MISSING_CL_ORD_ID(2, "MissingClOrdID"),

    /**
     * InvalidClOrdID
     */
    INVALID_CL_ORD_ID(3, "InvalidClOrdID"),

    /**
     * MissingEFID
     */
    MISSING_EFID(4, "MissingEFID"),

    /**
     * InvalidEFID
     */
    INVALID_EFID(5, "InvalidEFID"),

    /**
     * MissingUnderlyingOrSeries
     */
    MISSING_UNDERLYING_OR_SERIES(6, "MissingUnderlyingOrSeries"),

    /**
     * InvalidUnderlyingOrSeries
     */
    INVALID_UNDERLYING_OR_SERIES(7, "InvalidUnderlyingOrSeries"),

    /**
     * MissingUnderlier
     */
    MISSING_UNDERLIER(8, "MissingUnderlier"),

    /**
     * InvalidUnderlier
     */
    INVALID_UNDERLIER(9, "InvalidUnderlier"),

    /**
     * MissingOptionsSecurityID
     */
    MISSING_OPTIONS_SECURITY_ID(10, "MissingOptionsSecurityID"),

    /**
     * InvalidOptionsSecurityID
     */
    INVALID_OPTIONS_SECURITY_ID(11, "InvalidOptionsSecurityID"),

    /**
     * MissingCancelGroupID
     */
    MISSING_CANCEL_GROUP_ID(12, "MissingCancelGroupID"),

    /**
     * InvalidCancelGroupID
     */
    INVALID_CANCEL_GROUP_ID(13, "InvalidCancelGroupID"),

    /**
     * MissingMassCancelInst
     */
    MISSING_MASS_CANCEL_INST(14, "MissingMassCancelInst"),

    /**
     * InvalidMassCancelInst
     */
    INVALID_MASS_CANCEL_INST(15, "InvalidMassCancelInst"),

    /**
     * MassCancelInProgress
     */
    MASS_CANCEL_IN_PROGRESS(17, "MassCancelInProgress"),

    /**
     * MissingSendingTime
     */
    MISSING_SENDING_TIME(18, "MissingSendingTime"),

    /**
     * InvalidSendingTime
     */
    INVALID_SENDING_TIME(19, "InvalidSendingTime"),

    /**
     * InvalidOptionsSecurityIDForUnderlier
     */
    INVALID_OPTIONS_SECURITY_ID_FOR_UNDERLIER(20, "InvalidOptionsSecurityIDForUnderlier"),

    /**
     * NullValue
     */
    NULL_VALUE(65535, "NullValue");

    private final int wire;

    private final String description;

    MassCancelRejectReason(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<MassCancelRejectReason> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(OTHER);
            case 1 -> Optional.of(DUPLICATE_CL_ORD_ID);
            case 2 -> Optional.of(MISSING_CL_ORD_ID);
            case 3 -> Optional.of(INVALID_CL_ORD_ID);
            case 4 -> Optional.of(MISSING_EFID);
            case 5 -> Optional.of(INVALID_EFID);
            case 6 -> Optional.of(MISSING_UNDERLYING_OR_SERIES);
            case 7 -> Optional.of(INVALID_UNDERLYING_OR_SERIES);
            case 8 -> Optional.of(MISSING_UNDERLIER);
            case 9 -> Optional.of(INVALID_UNDERLIER);
            case 10 -> Optional.of(MISSING_OPTIONS_SECURITY_ID);
            case 11 -> Optional.of(INVALID_OPTIONS_SECURITY_ID);
            case 12 -> Optional.of(MISSING_CANCEL_GROUP_ID);
            case 13 -> Optional.of(INVALID_CANCEL_GROUP_ID);
            case 14 -> Optional.of(MISSING_MASS_CANCEL_INST);
            case 15 -> Optional.of(INVALID_MASS_CANCEL_INST);
            case 17 -> Optional.of(MASS_CANCEL_IN_PROGRESS);
            case 18 -> Optional.of(MISSING_SENDING_TIME);
            case 19 -> Optional.of(INVALID_SENDING_TIME);
            case 20 -> Optional.of(INVALID_OPTIONS_SECURITY_ID_FOR_UNDERLIER);
            case 65535 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
