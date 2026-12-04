package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Reason for rejecting the given mass order cancel request
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelRejectionReason {

    /**
     * Other
     */
    OTHER(99, "Other"),

    /**
     * Not applicable
     */
    NA(101, "Not applicable"),

    /**
     * Unknown instrument
     */
    UNKNOWN_INSTRUMENT(1001, "Unknown instrument"),

    /**
     * Missing Executing Trader repeating group
     */
    INVALID_EXECUTION_TRADER(1005, "Missing Executing Trader repeating group"),

    /**
     * Unknown market segment ID
     */
    UNKNOWN_MARKET_SEGMENT_ID(1016, "Unknown market segment ID"),

    /**
     * Unknown connection ID
     */
    UNKNOWN_CONNECTION_ID(1017, "Unknown connection ID"),

    /**
     * Instrument forbidden
     */
    INSTRUMENT_FORBIDDEN(1053, "Instrument forbidden"),

    /**
     * Market segment ID forbidden
     */
    MARKET_SEGMENT_ID_FORBIDDEN(1054, "Market segment ID forbidden"),

    /**
     * Operation on redistributed instruments forbidden
     */
    OPERATION_ON_REDISTRIBUTED_INSTRUMENTS_FORBIDDEN(1056, "Operation on redistributed instruments forbidden"),

    /**
     * Request not allowed on sponsored connection
     */
    REQUEST_NOT_ALLOWED_ON_SPONSORED_CONNECTION(2025, "Request not allowed on sponsored connection");

    private final int wire;

    private final String description;

    MassCancelRejectionReason(int wire, String description) {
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
    public static Optional<MassCancelRejectionReason> fromWire(int wire) {
        return switch (wire) {
            case 99 -> Optional.of(OTHER);
            case 101 -> Optional.of(NA);
            case 1001 -> Optional.of(UNKNOWN_INSTRUMENT);
            case 1005 -> Optional.of(INVALID_EXECUTION_TRADER);
            case 1016 -> Optional.of(UNKNOWN_MARKET_SEGMENT_ID);
            case 1017 -> Optional.of(UNKNOWN_CONNECTION_ID);
            case 1053 -> Optional.of(INSTRUMENT_FORBIDDEN);
            case 1054 -> Optional.of(MARKET_SEGMENT_ID_FORBIDDEN);
            case 1056 -> Optional.of(OPERATION_ON_REDISTRIBUTED_INSTRUMENTS_FORBIDDEN);
            case 2025 -> Optional.of(REQUEST_NOT_ALLOWED_ON_SPONSORED_CONNECTION);
            default -> Optional.empty();
        };
    }
}
