package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.enums;

import java.util.Optional;

/**
 * Identifies the type of request message that was rejected.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RejectType {

    /**
     * Order Or Cancel Replace Reject
     */
    ORDER_OR_CANCEL_REPLACE_REJECT((short) 1, "Order Or Cancel Replace Reject"),

    /**
     * Modify Request Reject
     */
    MODIFY_REQUEST_REJECT((short) 2, "Modify Request Reject"),

    /**
     * Cancel Request Reject
     */
    CANCEL_REQUEST_REJECT((short) 3, "Cancel Request Reject"),

    /**
     * New Bulk Quote Reject
     */
    NEW_BULK_QUOTE_REJECT((short) 5, "New Bulk Quote Reject"),

    /**
     * Risk Limit Update Request Reject
     */
    RISK_LIMIT_UPDATE_REQUEST_REJECT((short) 7, "Risk Limit Update Request Reject"),

    /**
     * Bulk Cancel Request Reject Options
     */
    BULK_CANCEL_REQUEST_REJECT_OPTIONS((short) 8, "Bulk Cancel Request Reject Options"),

    /**
     * Cross Order Reject
     */
    CROSS_ORDER_REJECT((short) 9, "Cross Order Reject"),

    /**
     * New Complex Series Request Reject
     */
    NEW_COMPLEX_SERIES_REQUEST_REJECT((short) 10, "New Complex Series Request Reject"),

    /**
     * Risk Action Request Reject
     */
    RISK_ACTION_REQUEST_REJECT((short) 11, "Risk Action Request Reject");

    private final short wire;

    private final String description;

    RejectType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<RejectType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(ORDER_OR_CANCEL_REPLACE_REJECT);
            case 2 -> Optional.of(MODIFY_REQUEST_REJECT);
            case 3 -> Optional.of(CANCEL_REQUEST_REJECT);
            case 5 -> Optional.of(NEW_BULK_QUOTE_REJECT);
            case 7 -> Optional.of(RISK_LIMIT_UPDATE_REQUEST_REJECT);
            case 8 -> Optional.of(BULK_CANCEL_REQUEST_REJECT_OPTIONS);
            case 9 -> Optional.of(CROSS_ORDER_REJECT);
            case 10 -> Optional.of(NEW_COMPLEX_SERIES_REQUEST_REJECT);
            case 11 -> Optional.of(RISK_ACTION_REQUEST_REJECT);
            default -> Optional.empty();
        };
    }
}
