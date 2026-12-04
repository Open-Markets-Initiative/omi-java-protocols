package omi.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

import java.util.Optional;

/**
 * Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelStatus {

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
     * Cannot Find Order With Target Client Order Id
     */
    CANNOT_FIND_ORDER_WITH_TARGET_CLIENT_ORDER_ID('D', "Cannot Find Order With Target Client Order Id"),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('I', "Invalid Mpid"),

    /**
     * Mpid Does Not Match Target Order
     */
    MPID_DOES_NOT_MATCH_TARGET_ORDER('J', "Mpid Does Not Match Target Order"),

    /**
     * Invalid For Current Trading Status
     */
    INVALID_FOR_CURRENT_TRADING_STATUS('N', "Invalid For Current Trading Status"),

    /**
     * Invalid Client Order Id
     */
    INVALID_CLIENT_ORDER_ID('O', "Invalid Client Order Id"),

    /**
     * Invalid Instrument Id
     */
    INVALID_INSTRUMENT_ID('S', "Invalid Instrument Id"),

    /**
     * Invalid Target Order Id
     */
    INVALID_TARGET_ORDER_ID('T', "Invalid Target Order Id"),

    /**
     * Invalid Order Id Or Its Use
     */
    INVALID_ORDER_ID_OR_ITS_USE('e', "Invalid Order Id Or Its Use"),

    /**
     * Request Not Permitted
     */
    REQUEST_NOT_PERMITTED('f', "Request Not Permitted"),

    /**
     * Invalid Operator Id
     */
    INVALID_OPERATOR_ID('g', "Invalid Operator Id"),

    /**
     * Invalid Operator Location
     */
    INVALID_OPERATOR_LOCATION('h', "Invalid Operator Location"),

    /**
     * Undefined Reason
     */
    UNDEFINED_REASON('Z', "Undefined Reason"),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*', "Downgraded From Older Version");

    private final char wire;

    private final String description;

    CancelStatus(char wire, String description) {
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
    public static Optional<CancelStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(SUCCESSFUL);
            case 'A' -> Optional.of(DUPLICATE_CLIENT_ORDER_ID);
            case 'B' -> Optional.of(NOT_IN_LIVE_ORDER_WINDOW);
            case 'D' -> Optional.of(CANNOT_FIND_ORDER_WITH_TARGET_CLIENT_ORDER_ID);
            case 'I' -> Optional.of(INVALID_MPID);
            case 'J' -> Optional.of(MPID_DOES_NOT_MATCH_TARGET_ORDER);
            case 'N' -> Optional.of(INVALID_FOR_CURRENT_TRADING_STATUS);
            case 'O' -> Optional.of(INVALID_CLIENT_ORDER_ID);
            case 'S' -> Optional.of(INVALID_INSTRUMENT_ID);
            case 'T' -> Optional.of(INVALID_TARGET_ORDER_ID);
            case 'e' -> Optional.of(INVALID_ORDER_ID_OR_ITS_USE);
            case 'f' -> Optional.of(REQUEST_NOT_PERMITTED);
            case 'g' -> Optional.of(INVALID_OPERATOR_ID);
            case 'h' -> Optional.of(INVALID_OPERATOR_LOCATION);
            case 'Z' -> Optional.of(UNDEFINED_REASON);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
