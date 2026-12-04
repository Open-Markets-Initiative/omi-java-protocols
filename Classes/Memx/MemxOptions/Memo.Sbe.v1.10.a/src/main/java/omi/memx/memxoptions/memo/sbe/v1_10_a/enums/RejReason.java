package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * Code to identify reason for cancel rejection.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RejReason {

    /**
     * Other
     */
    OTHER(0, "Other"),

    /**
     * MissingClOrdID
     */
    MISSING_CL_ORD_ID(1, "MissingClOrdID"),

    /**
     * InvalidClOrdID
     */
    INVALID_CL_ORD_ID(2, "InvalidClOrdID"),

    /**
     * MissingLockoutID
     */
    MISSING_LOCKOUT_ID(3, "MissingLockoutID"),

    /**
     * InvalidLockoutID
     */
    INVALID_LOCKOUT_ID(4, "InvalidLockoutID"),

    /**
     * UnknownLockoutID
     */
    UNKNOWN_LOCKOUT_ID(5, "UnknownLockoutID"),

    /**
     * NoLockoutsActive
     */
    NO_LOCKOUTS_ACTIVE(6, "NoLockoutsActive"),

    /**
     * MissingEFID
     */
    MISSING_EFID(7, "MissingEFID"),

    /**
     * InvalidEFID
     */
    INVALID_EFID(8, "InvalidEFID"),

    /**
     * MissingUnderlier
     */
    MISSING_UNDERLIER(9, "MissingUnderlier"),

    /**
     * InvalidUnderlier
     */
    INVALID_UNDERLIER(10, "InvalidUnderlier"),

    /**
     * MissingEFIDOrUnderlier
     */
    MISSING_EFID_OR_UNDERLIER(11, "MissingEFIDOrUnderlier"),

    /**
     * InvalidUnderlierForLockoutId
     */
    INVALID_UNDERLIER_FOR_LOCKOUT_ID(12, "InvalidUnderlierForLockoutId"),

    /**
     * NullValue
     */
    NULL_VALUE(65535, "NullValue");

    private final int wire;

    private final String description;

    RejReason(int wire, String description) {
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
    public static Optional<RejReason> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(OTHER);
            case 1 -> Optional.of(MISSING_CL_ORD_ID);
            case 2 -> Optional.of(INVALID_CL_ORD_ID);
            case 3 -> Optional.of(MISSING_LOCKOUT_ID);
            case 4 -> Optional.of(INVALID_LOCKOUT_ID);
            case 5 -> Optional.of(UNKNOWN_LOCKOUT_ID);
            case 6 -> Optional.of(NO_LOCKOUTS_ACTIVE);
            case 7 -> Optional.of(MISSING_EFID);
            case 8 -> Optional.of(INVALID_EFID);
            case 9 -> Optional.of(MISSING_UNDERLIER);
            case 10 -> Optional.of(INVALID_UNDERLIER);
            case 11 -> Optional.of(MISSING_EFID_OR_UNDERLIER);
            case 12 -> Optional.of(INVALID_UNDERLIER_FOR_LOCKOUT_ID);
            case 65535 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
