package omi.cboe.bxeequities.binaryorderentry.boe3.v1_4.enums;

import java.util.Optional;

/**
 * type of message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum FirmMessageType {

    /**
     * A Login Request message must be sent as the first message upon connection
     */
    LOGIN_REQUEST_MESSAGE(1, "A Login Request message must be sent as the first message upon connection"),

    /**
     * A Login Request message must be sent as the first message upon connection
     */
    LOGOUT_REQUEST_MESSAGE(2, "A Login Request message must be sent as the first message upon connection"),

    /**
     * Client Heartbeat
     */
    CLIENT_HEARTBEAT_MESSAGE(3, "Client Heartbeat"),

    /**
     * Submits a new order; every field is fixed and must be present
     */
    NEW_ORDER_EU_EQUITIES_V1(7001, "Submits a new order; every field is fixed and must be present"),

    /**
     * Requests cancellation of a resting order
     */
    CANCEL_ORDER_EU_EQUITIES_V1(7003, "Requests cancellation of a resting order"),

    /**
     * Requests modification of the price, quantity, type or expiry of a resting order
     */
    MODIFY_ORDER_EU_EQUITIES_V1(7002, "Requests modification of the price, quantity, type or expiry of a resting order"),

    /**
     * Requests cancellation of a group of orders across all of the firm's sessions; accepted only on purge ports
     */
    PURGE_ORDERS_EU_EQUITIES_V1(7004, "Requests cancellation of a group of orders across all of the firm's sessions; accepted only on purge ports"),

    /**
     * Releases a self-imposed lockout set by a Purge Orders message
     */
    PURGE_RESET_EU_EQUITIES_V1(7005, "Releases a self-imposed lockout set by a Purge Orders message");

    private final int wire;

    private final String description;

    FirmMessageType(int wire, String description) {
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
    public static Optional<FirmMessageType> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(LOGIN_REQUEST_MESSAGE);
            case 2 -> Optional.of(LOGOUT_REQUEST_MESSAGE);
            case 3 -> Optional.of(CLIENT_HEARTBEAT_MESSAGE);
            case 7001 -> Optional.of(NEW_ORDER_EU_EQUITIES_V1);
            case 7003 -> Optional.of(CANCEL_ORDER_EU_EQUITIES_V1);
            case 7002 -> Optional.of(MODIFY_ORDER_EU_EQUITIES_V1);
            case 7004 -> Optional.of(PURGE_ORDERS_EU_EQUITIES_V1);
            case 7005 -> Optional.of(PURGE_RESET_EU_EQUITIES_V1);
            default -> Optional.empty();
        };
    }
}
