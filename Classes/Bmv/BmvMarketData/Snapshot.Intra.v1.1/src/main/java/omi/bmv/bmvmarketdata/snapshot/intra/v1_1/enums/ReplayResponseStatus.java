package omi.bmv.bmvmarketdata.snapshot.intra.v1_1.enums;

import java.util.Optional;

/**
 * Replay status (Document label: Status)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReplayResponseStatus {

    /**
     * Accepted Request
     */
    ACCEPTED_REQUEST('A', "Accepted Request"),

    /**
     * Invalid Market Data Group
     */
    INVALID_MARKET_DATA_GROUP('B', "Invalid Market Data Group"),

    /**
     * Unavailable Service
     */
    UNAVAILABLE_SERVICE('D', "Unavailable Service"),

    /**
     * Not Logged In
     */
    NOT_LOGGED_IN('E', "Not Logged In"),

    /**
     * Surpass Requests Limit
     */
    SURPASS_REQUESTS_LIMIT('F', "Surpass Requests Limit"),

    /**
     * Out Of Range
     */
    OUT_OF_RANGE('G', "Out Of Range"),

    /**
     * First Invalid Message
     */
    FIRST_INVALID_MESSAGE('J', "First Invalid Message"),

    /**
     * Invalid Quantity
     */
    INVALID_QUANTITY('K', "Invalid Quantity");

    private final char wire;

    private final String description;

    ReplayResponseStatus(char wire, String description) {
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
    public static Optional<ReplayResponseStatus> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ACCEPTED_REQUEST);
            case 'B' -> Optional.of(INVALID_MARKET_DATA_GROUP);
            case 'D' -> Optional.of(UNAVAILABLE_SERVICE);
            case 'E' -> Optional.of(NOT_LOGGED_IN);
            case 'F' -> Optional.of(SURPASS_REQUESTS_LIMIT);
            case 'G' -> Optional.of(OUT_OF_RANGE);
            case 'J' -> Optional.of(FIRST_INVALID_MESSAGE);
            case 'K' -> Optional.of(INVALID_QUANTITY);
            default -> Optional.empty();
        };
    }
}
