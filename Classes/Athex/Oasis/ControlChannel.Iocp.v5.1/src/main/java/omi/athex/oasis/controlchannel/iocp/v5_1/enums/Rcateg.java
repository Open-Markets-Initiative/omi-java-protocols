package omi.athex.oasis.controlchannel.iocp.v5_1.enums;

import java.util.Optional;

/**
 * Retransmission category
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Rcateg {

    /**
     * All instrument summaries
     */
    ALL_INSTRUMENT_SUMMARIES('G', "All instrument summaries"),

    /**
     * All real time data feed (time-sensitive) or all relaxed data feed (relaxed)
     */
    ALL_DATA_FEED('A', "All real time data feed (time-sensitive) or all relaxed data feed (relaxed)");

    private final char wire;

    private final String description;

    Rcateg(char wire, String description) {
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
    public static Optional<Rcateg> fromWire(char wire) {
        return switch (wire) {
            case 'G' -> Optional.of(ALL_INSTRUMENT_SUMMARIES);
            case 'A' -> Optional.of(ALL_DATA_FEED);
            default -> Optional.empty();
        };
    }
}
