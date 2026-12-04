package omi.aquis.aquisequities.tradingprotocol.atp.v2_10_3.enums;

import java.util.Optional;

/**
 * Login result code
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ResultCode {

    /**
     * Set to 0 for successful login
     */
    SUCCESSFUL_LOGIN((short) 0, "Set to 0 for successful login"),

    /**
     * Already Logged In
     */
    ALREADY_LOGGED_IN((short) 1, "Already Logged In"),

    /**
     * Sequence Number Error
     */
    SEQUENCE_NUMBER_ERROR((short) 2, "Sequence Number Error"),

    /**
     * Unsupported Protocol
     */
    UNSUPPORTED_PROTOCOL((short) 3, "Unsupported Protocol"),

    /**
     * Failed Authentication (incorrect password)
     */
    FAILED_AUTHENTICATION((short) 4, "Failed Authentication (incorrect password)"),

    /**
     * Unknown Source Network
     */
    UNKNOWN_SOURCE_NETWORK((short) 5, "Unknown Source Network");

    private final short wire;

    private final String description;

    ResultCode(short wire, String description) {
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
    public static Optional<ResultCode> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(SUCCESSFUL_LOGIN);
            case 1 -> Optional.of(ALREADY_LOGGED_IN);
            case 2 -> Optional.of(SEQUENCE_NUMBER_ERROR);
            case 3 -> Optional.of(UNSUPPORTED_PROTOCOL);
            case 4 -> Optional.of(FAILED_AUTHENTICATION);
            case 5 -> Optional.of(UNKNOWN_SOURCE_NETWORK);
            default -> Optional.empty();
        };
    }
}
