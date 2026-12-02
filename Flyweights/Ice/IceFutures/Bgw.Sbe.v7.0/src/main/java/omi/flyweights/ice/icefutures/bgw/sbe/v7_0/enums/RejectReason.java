package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * rejectReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RejectReason {

    /**
     * TooLateToCancel
     */
    TOO_LATE_TO_CANCEL((short) 0),

    /**
     * UnknownSymbol
     */
    UNKNOWN_SYMBOL((short) 1),

    /**
     * ExchangeClosed
     */
    EXCHANGE_CLOSED((short) 2),

    /**
     * OrderExceedsLimit
     */
    ORDER_EXCEEDS_LIMIT((short) 3),

    /**
     * UnableToProcessRequest
     */
    UNABLE_TO_PROCESS_REQUEST((short) 4),

    /**
     * UnknownOrder
     */
    UNKNOWN_ORDER((short) 5),

    /**
     * DuplicateOrder
     */
    DUPLICATE_ORDER((short) 6),

    /**
     * MissingPermissions
     */
    MISSING_PERMISSIONS((short) 7),

    /**
     * UserDefined
     */
    USER_DEFINED((short) 9),

    /**
     * CancelOrReplacePending
     */
    CANCEL_OR_REPLACE_PENDING((short) 10),

    /**
     * Unsupported
     */
    UNSUPPORTED((short) 11),

    /**
     * RiskProtectionActive
     */
    RISK_PROTECTION_ACTIVE((short) 12),

    /**
     * rejectReason
     */
    NO_VALUE((short) 255);

    private static final RejectReason[] BY_WIRE = new RejectReason[256];

    static {
        for (RejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RejectReason(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RejectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
