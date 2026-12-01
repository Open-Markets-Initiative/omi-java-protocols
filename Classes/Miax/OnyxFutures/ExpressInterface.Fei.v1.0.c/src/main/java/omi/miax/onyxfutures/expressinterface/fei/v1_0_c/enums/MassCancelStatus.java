package omi.miax.onyxfutures.expressinterface.fei.v1_0_c.enums;

import java.util.Optional;

/**
 * Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassCancelStatus {

    /**
     * Successful
     */
    SUCCESSFUL(' ', "Successful"),

    /**
     * Invalid Action
     */
    INVALID_ACTION('A', "Invalid Action"),

    /**
     * Invalid Scope
     */
    INVALID_SCOPE('B', "Invalid Scope"),

    /**
     * Invalid Purge Group
     */
    INVALID_PURGE_GROUP('C', "Invalid Purge Group"),

    /**
     * Not In Live Order Window
     */
    NOT_IN_LIVE_ORDER_WINDOW('D', "Not In Live Order Window"),

    /**
     * Invalid Product Group Code
     */
    INVALID_PRODUCT_GROUP_CODE('E', "Invalid Product Group Code"),

    /**
     * Invalid Product Type
     */
    INVALID_PRODUCT_TYPE('F', "Invalid Product Type"),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('I', "Invalid Mpid"),

    /**
     * Invalid Client Order Id
     */
    INVALID_CLIENT_ORDER_ID('O', "Invalid Client Order Id"),

    /**
     * Invalid Operator Id
     */
    INVALID_OPERATOR_ID('g', "Invalid Operator Id"),

    /**
     * Invalid Operator Location
     */
    INVALID_OPERATOR_LOCATION('h', "Invalid Operator Location"),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*', "Downgraded From Older Version"),

    /**
     * Undefined
     */
    UNDEFINED('Z', "Undefined");

    private final char wire;

    private final String description;

    MassCancelStatus(char wire, String description) {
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
    public static Optional<MassCancelStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(SUCCESSFUL);
            case 'A' -> Optional.of(INVALID_ACTION);
            case 'B' -> Optional.of(INVALID_SCOPE);
            case 'C' -> Optional.of(INVALID_PURGE_GROUP);
            case 'D' -> Optional.of(NOT_IN_LIVE_ORDER_WINDOW);
            case 'E' -> Optional.of(INVALID_PRODUCT_GROUP_CODE);
            case 'F' -> Optional.of(INVALID_PRODUCT_TYPE);
            case 'I' -> Optional.of(INVALID_MPID);
            case 'O' -> Optional.of(INVALID_CLIENT_ORDER_ID);
            case 'g' -> Optional.of(INVALID_OPERATOR_ID);
            case 'h' -> Optional.of(INVALID_OPERATOR_LOCATION);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            case 'Z' -> Optional.of(UNDEFINED);
            default -> Optional.empty();
        };
    }
}
