package omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums;

import java.util.Optional;

/**
 * Status details
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StatusDetails {

    /**
     * Acknowledgement
     */
    ACKNOWLEDGEMENT((short) 0, "Acknowledgement"),

    /**
     * Security Suspended
     */
    SECURITY_SUSPENDED((short) 1, "Security Suspended"),

    /**
     * Security Halted
     */
    SECURITY_HALTED((short) 2, "Security Halted"),

    /**
     * Unsupported Security
     */
    UNSUPPORTED_SECURITY((short) 3, "Unsupported Security"),

    /**
     * Invalid Market Maker
     */
    INVALID_MARKET_MAKER((short) 4, "Invalid Market Maker"),

    /**
     * Invalid Side
     */
    INVALID_SIDE((short) 5, "Invalid Side"),

    /**
     * Invalid Quantity
     */
    INVALID_QUANTITY((short) 6, "Invalid Quantity"),

    /**
     * Not Supported
     */
    NOT_SUPPORTED((short) 8, "Not Supported"),

    /**
     * Invalid Order Type
     */
    INVALID_ORDER_TYPE((short) 9, "Invalid Order Type"),

    /**
     * Internal Error
     */
    INTERNAL_ERROR((short) 10, "Internal Error"),

    /**
     * Not Authorised
     */
    NOT_AUTHORISED((short) 11, "Not Authorised"),

    /**
     * Market Closed
     */
    MARKET_CLOSED((short) 12, "Market Closed"),

    /**
     * Session Closed
     */
    SESSION_CLOSED((short) 13, "Session Closed");

    private final short wire;

    private final String description;

    StatusDetails(short wire, String description) {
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
    public static Optional<StatusDetails> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(ACKNOWLEDGEMENT);
            case 1 -> Optional.of(SECURITY_SUSPENDED);
            case 2 -> Optional.of(SECURITY_HALTED);
            case 3 -> Optional.of(UNSUPPORTED_SECURITY);
            case 4 -> Optional.of(INVALID_MARKET_MAKER);
            case 5 -> Optional.of(INVALID_SIDE);
            case 6 -> Optional.of(INVALID_QUANTITY);
            case 8 -> Optional.of(NOT_SUPPORTED);
            case 9 -> Optional.of(INVALID_ORDER_TYPE);
            case 10 -> Optional.of(INTERNAL_ERROR);
            case 11 -> Optional.of(NOT_AUTHORISED);
            case 12 -> Optional.of(MARKET_CLOSED);
            case 13 -> Optional.of(SESSION_CLOSED);
            default -> Optional.empty();
        };
    }
}
