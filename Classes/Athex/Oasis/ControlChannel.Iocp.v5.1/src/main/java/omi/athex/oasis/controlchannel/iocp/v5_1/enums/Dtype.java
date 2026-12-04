package omi.athex.oasis.controlchannel.iocp.v5_1.enums;

import java.util.Optional;

/**
 * Data feed type to start or stop: all real time data feed for a time-sensitive account, Other feeds for a relaxed one
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Dtype {

    /**
     * All real time data feed (security and derivatives data feed)
     */
    ALL_REAL_TIME_DATA_FEED('A', "All real time data feed (security and derivatives data feed)"),

    /**
     * Other feeds
     */
    OTHER_FEEDS('O', "Other feeds");

    private final char wire;

    private final String description;

    Dtype(char wire, String description) {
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
    public static Optional<Dtype> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ALL_REAL_TIME_DATA_FEED);
            case 'O' -> Optional.of(OTHER_FEEDS);
            default -> Optional.empty();
        };
    }
}
