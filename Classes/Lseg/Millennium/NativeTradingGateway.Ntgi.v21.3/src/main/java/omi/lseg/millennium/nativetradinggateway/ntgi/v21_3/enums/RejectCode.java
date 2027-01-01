package omi.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums;

import java.util.Optional;

/**
 * Code specifying the reason for the reject.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RejectCode {

    /**
     * The logon is accepted
     */
    ACCEPTED(0, "The logon is accepted"),

    /**
     * INVALID_USER_OR_CREDENTIALS
     */
    INVALID_USER_OR_CREDENTIALS(1, "INVALID_USER_OR_CREDENTIALS"),

    /**
     * USER_ALREADY_LOGGED_IN
     */
    USER_ALREADY_LOGGED_IN(2, "USER_ALREADY_LOGGED_IN"),

    /**
     * Internal Error. Concurrent login limit reached
     */
    CONCURRENT_LOGIN_LIMIT_REACHED(9903, "Internal Error. Concurrent login limit reached");

    private final int wire;

    private final String description;

    RejectCode(int wire, String description) {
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
    public static Optional<RejectCode> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(ACCEPTED);
            case 1 -> Optional.of(INVALID_USER_OR_CREDENTIALS);
            case 2 -> Optional.of(USER_ALREADY_LOGGED_IN);
            case 9903 -> Optional.of(CONCURRENT_LOGIN_LIMIT_REACHED);
            default -> Optional.empty();
        };
    }
}
