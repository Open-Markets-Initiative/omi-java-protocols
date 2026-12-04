package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * RejectCode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RejectCode {

    /**
     * SessionBlocked
     */
    SESSION_BLOCKED('B', "SessionBlocked"),

    /**
     * Credentials
     */
    CREDENTIALS('C', "Credentials"),

    /**
     * DuplicateId
     */
    DUPLICATE_ID('D', "DuplicateId"),

    /**
     * AlreadyEstablished
     */
    ALREADY_ESTABLISHED('E', "AlreadyEstablished"),

    /**
     * FlowTypeNotSupported
     */
    FLOW_TYPE_NOT_SUPPORTED('F', "FlowTypeNotSupported"),

    /**
     * KeepaliveInterval
     */
    KEEPALIVE_INTERVAL('K', "KeepaliveInterval"),

    /**
     * Unnegotiated
     */
    UNNEGOTIATED('N', "Unnegotiated"),

    /**
     * Unspecified
     */
    UNSPECIFIED('U', "Unspecified");

    private final char wire;

    private final String description;

    RejectCode(char wire, String description) {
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
    public static Optional<RejectCode> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(SESSION_BLOCKED);
            case 'C' -> Optional.of(CREDENTIALS);
            case 'D' -> Optional.of(DUPLICATE_ID);
            case 'E' -> Optional.of(ALREADY_ESTABLISHED);
            case 'F' -> Optional.of(FLOW_TYPE_NOT_SUPPORTED);
            case 'K' -> Optional.of(KEEPALIVE_INTERVAL);
            case 'N' -> Optional.of(UNNEGOTIATED);
            case 'U' -> Optional.of(UNSPECIFIED);
            default -> Optional.empty();
        };
    }
}
