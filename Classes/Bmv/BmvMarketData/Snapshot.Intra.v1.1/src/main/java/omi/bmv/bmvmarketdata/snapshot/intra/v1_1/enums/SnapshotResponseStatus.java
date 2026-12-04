package omi.bmv.bmvmarketdata.snapshot.intra.v1_1.enums;

import java.util.Optional;

/**
 * Snapshot status (Document label: Status)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SnapshotResponseStatus {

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
     * Invalid Snapshot Type
     */
    INVALID_SNAPSHOT_TYPE('H', "Invalid Snapshot Type"),

    /**
     * Invalid Identifier Instrument
     */
    INVALID_IDENTIFIER_INSTRUMENT('I', "Invalid Identifier Instrument"),

    /**
     * Market Data Combination Unavailable Snapshot Type
     */
    MARKET_DATA_COMBINATION_UNAVAILABLE_SNAPSHOT_TYPE('L', "Market Data Combination Unavailable Snapshot Type"),

    /**
     * Empty Information From Requested Instrument
     */
    EMPTY_INFORMATION_FROM_REQUESTED_INSTRUMENT('M', "Empty Information From Requested Instrument"),

    /**
     * Invalid Sample
     */
    INVALID_SAMPLE('S', "Invalid Sample");

    private final char wire;

    private final String description;

    SnapshotResponseStatus(char wire, String description) {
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
    public static Optional<SnapshotResponseStatus> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ACCEPTED_REQUEST);
            case 'B' -> Optional.of(INVALID_MARKET_DATA_GROUP);
            case 'D' -> Optional.of(UNAVAILABLE_SERVICE);
            case 'E' -> Optional.of(NOT_LOGGED_IN);
            case 'F' -> Optional.of(SURPASS_REQUESTS_LIMIT);
            case 'H' -> Optional.of(INVALID_SNAPSHOT_TYPE);
            case 'I' -> Optional.of(INVALID_IDENTIFIER_INSTRUMENT);
            case 'L' -> Optional.of(MARKET_DATA_COMBINATION_UNAVAILABLE_SNAPSHOT_TYPE);
            case 'M' -> Optional.of(EMPTY_INFORMATION_FROM_REQUESTED_INSTRUMENT);
            case 'S' -> Optional.of(INVALID_SAMPLE);
            default -> Optional.empty();
        };
    }
}
