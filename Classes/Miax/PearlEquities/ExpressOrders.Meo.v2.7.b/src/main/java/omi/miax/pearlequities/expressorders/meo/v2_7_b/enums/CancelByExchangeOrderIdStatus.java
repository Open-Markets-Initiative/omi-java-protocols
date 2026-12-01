package omi.miax.pearlequities.expressorders.meo.v2_7_b.enums;

import java.util.Optional;

/**
 * Cancel By Exchange Order ID Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelByExchangeOrderIdStatus {

    /**
     * Successful
     */
    SUCCESSFUL(' ', "Successful"),

    /**
     * Duplicate Client Order Id
     */
    DUPLICATE_CLIENT_ORDER_ID('A', "Duplicate Client Order Id"),

    /**
     * Not In Live Order Window
     */
    NOT_IN_LIVE_ORDER_WINDOW('B', "Not In Live Order Window"),

    /**
     * Matching Engine Is Not Available
     */
    MATCHING_ENGINE_IS_NOT_AVAILABLE('C', "Matching Engine Is Not Available"),

    /**
     * Cannot Find Order With Specified Order Id
     */
    CANNOT_FIND_ORDER_WITH_SPECIFIED_ORDER_ID('D', "Cannot Find Order With Specified Order Id"),

    /**
     * Exceeded Test Symbol Throttle Or Test Symbol Not Allowed
     */
    EXCEEDED_TEST_SYMBOL_THROTTLE_OR_TEST_SYMBOL_NOT_ALLOWED('E', "Exceeded Test Symbol Throttle Or Test Symbol Not Allowed"),

    /**
     * Routed Order Already Pending Cancel
     */
    ROUTED_ORDER_ALREADY_PENDING_CANCEL('F', "Routed Order Already Pending Cancel"),

    /**
     * Cannot Cancel Order Submitted By A Fix Session
     */
    CANNOT_CANCEL_ORDER_SUBMITTED_BY_A_FIX_SESSION('G', "Cannot Cancel Order Submitted By A Fix Session"),

    /**
     * Invalid Order Id
     */
    INVALID_ORDER_ID('H', "Invalid Order Id"),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('I', "Invalid Mpid"),

    /**
     * Invalid Client Order Id
     */
    INVALID_CLIENT_ORDER_ID('O', "Invalid Client Order Id"),

    /**
     * Request Is Not Permitted For This Session
     */
    REQUEST_IS_NOT_PERMITTED_FOR_THIS_SESSION('P', "Request Is Not Permitted For This Session"),

    /**
     * Specified Mpid Does Not Match Target Order
     */
    SPECIFIED_MPID_DOES_NOT_MATCH_TARGET_ORDER('Q', "Specified Mpid Does Not Match Target Order"),

    /**
     * Invalid Symbol Id
     */
    INVALID_SYMBOL_ID('S', "Invalid Symbol Id"),

    /**
     * Mpid Not Permitted
     */
    MPID_NOT_PERMITTED('X', "Mpid Not Permitted"),

    /**
     * Undefined Reason
     */
    UNDEFINED_REASON('Z', "Undefined Reason"),

    /**
     * Cancellation Request Is Routed To Another Market And Pending Completion
     */
    CANCELLATION_REQUEST_IS_ROUTED_TO_ANOTHER_MARKET_AND_PENDING_COMPLETION('c', "Cancellation Request Is Routed To Another Market And Pending Completion"),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*', "Downgraded From Older Version");

    private final char wire;

    private final String description;

    CancelByExchangeOrderIdStatus(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<CancelByExchangeOrderIdStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(SUCCESSFUL);
            case 'A' -> Optional.of(DUPLICATE_CLIENT_ORDER_ID);
            case 'B' -> Optional.of(NOT_IN_LIVE_ORDER_WINDOW);
            case 'C' -> Optional.of(MATCHING_ENGINE_IS_NOT_AVAILABLE);
            case 'D' -> Optional.of(CANNOT_FIND_ORDER_WITH_SPECIFIED_ORDER_ID);
            case 'E' -> Optional.of(EXCEEDED_TEST_SYMBOL_THROTTLE_OR_TEST_SYMBOL_NOT_ALLOWED);
            case 'F' -> Optional.of(ROUTED_ORDER_ALREADY_PENDING_CANCEL);
            case 'G' -> Optional.of(CANNOT_CANCEL_ORDER_SUBMITTED_BY_A_FIX_SESSION);
            case 'H' -> Optional.of(INVALID_ORDER_ID);
            case 'I' -> Optional.of(INVALID_MPID);
            case 'O' -> Optional.of(INVALID_CLIENT_ORDER_ID);
            case 'P' -> Optional.of(REQUEST_IS_NOT_PERMITTED_FOR_THIS_SESSION);
            case 'Q' -> Optional.of(SPECIFIED_MPID_DOES_NOT_MATCH_TARGET_ORDER);
            case 'S' -> Optional.of(INVALID_SYMBOL_ID);
            case 'X' -> Optional.of(MPID_NOT_PERMITTED);
            case 'Z' -> Optional.of(UNDEFINED_REASON);
            case 'c' -> Optional.of(CANCELLATION_REQUEST_IS_ROUTED_TO_ANOTHER_MARKET_AND_PENDING_COMPLETION);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
