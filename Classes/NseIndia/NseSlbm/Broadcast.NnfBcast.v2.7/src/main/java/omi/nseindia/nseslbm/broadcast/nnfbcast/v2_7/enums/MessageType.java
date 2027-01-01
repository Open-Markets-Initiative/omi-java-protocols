package omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

import java.util.Optional;

/**
 * Header, report data, depository data or trailer
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Header
     */
    HEADER('H', "Header"),

    /**
     * Report data
     */
    REPORT_DATA('R', "Report data"),

    /**
     * Data for depository securities
     */
    DEPOSITORY_DATA('D', "Data for depository securities"),

    /**
     * Trailer record
     */
    TRAILER('T', "Trailer record");

    private final char wire;

    private final String description;

    MessageType(char wire, String description) {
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
    public static Optional<MessageType> fromWire(char wire) {
        return switch (wire) {
            case 'H' -> Optional.of(HEADER);
            case 'R' -> Optional.of(REPORT_DATA);
            case 'D' -> Optional.of(DEPOSITORY_DATA);
            case 'T' -> Optional.of(TRAILER);
            default -> Optional.empty();
        };
    }
}
