package omi.imperative.intelligentcross.snapshot.aspen.v1_08.enums;

import java.util.Optional;

/**
 * Reject Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReasonCode {

    /**
     * Invalid User/Password
     */
    INVALID_USER_PASSWORD('A', "Invalid User/Password"),

    /**
     * Invalid Sequence
     */
    INVALID_SEQUENCE('B', "Invalid Sequence"),

    /**
     * Invalid Market Day/Feed Id
     */
    INVALID_MARKET_DAY_FEED_ID('S', "Invalid Market Day/Feed Id");

    private final char wire;

    private final String description;

    ReasonCode(char wire, String description) {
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
    public static Optional<ReasonCode> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(INVALID_USER_PASSWORD);
            case 'B' -> Optional.of(INVALID_SEQUENCE);
            case 'S' -> Optional.of(INVALID_MARKET_DAY_FEED_ID);
            default -> Optional.empty();
        };
    }
}
