package omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.enums;

import java.util.Optional;

/**
 * See Login/out Reject Reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RejectReason {

    /**
     * No request received, didn't receive a login within 1 s
     */
    NO_REQUEST_RECEIVED((short) 1, "No request received, didn't receive a login within 1 s"),

    /**
     * Unauthorized
     */
    UNAUTHORIZED((short) 2, "Unauthorized"),

    /**
     * Already logged in
     */
    ALREADY_LOGGED_IN((short) 3, "Already logged in"),

    /**
     * Bad protocol version
     */
    BAD_PROTOCOL_VERSION((short) 4, "Bad protocol version");

    private final short wire;

    private final String description;

    RejectReason(short wire, String description) {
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
    public static Optional<RejectReason> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NO_REQUEST_RECEIVED);
            case 2 -> Optional.of(UNAUTHORIZED);
            case 3 -> Optional.of(ALREADY_LOGGED_IN);
            case 4 -> Optional.of(BAD_PROTOCOL_VERSION);
            default -> Optional.empty();
        };
    }
}
