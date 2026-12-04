package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Reason for rejecting the given mass order cancel request
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelRejectionReason {

    /**
     * Other
     */
    OTHER(99),

    /**
     * Not applicable
     */
    NA(101),

    /**
     * Unknown instrument
     */
    UNKNOWN_INSTRUMENT(1001),

    /**
     * Missing Executing Trader repeating group
     */
    INVALID_EXECUTION_TRADER(1005),

    /**
     * Unknown market segment ID
     */
    UNKNOWN_MARKET_SEGMENT_ID(1016),

    /**
     * Unknown connection ID
     */
    UNKNOWN_CONNECTION_ID(1017),

    /**
     * Instrument forbidden
     */
    INSTRUMENT_FORBIDDEN(1053),

    /**
     * Market segment ID forbidden
     */
    MARKET_SEGMENT_ID_FORBIDDEN(1054),

    /**
     * Operation on redistributed instruments forbidden
     */
    OPERATION_ON_REDISTRIBUTED_INSTRUMENTS_FORBIDDEN(1056),

    /**
     * Request not allowed on sponsored connection
     */
    REQUEST_NOT_ALLOWED_ON_SPONSORED_CONNECTION(2025);

    private static final MassCancelRejectionReason[] VALUES = values();

    private final int wire;

    MassCancelRejectionReason(int wire) {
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
    public static MassCancelRejectionReason get(int wire) {
        for (MassCancelRejectionReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
