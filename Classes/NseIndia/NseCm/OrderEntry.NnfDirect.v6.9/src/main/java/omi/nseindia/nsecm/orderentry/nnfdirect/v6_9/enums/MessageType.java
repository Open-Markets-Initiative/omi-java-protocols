package omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.enums;

import java.util.Optional;

/**
 * Selects the header, report data or trailer record
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Header of report on market statistics
     */
    HEADER('H', "Header of report on market statistics"),

    /**
     * Report on market statistics
     */
    REPORT_DATA('R', "Report on market statistics"),

    /**
     * Data for depository securities begins
     */
    DATA('D', "Data for depository securities begins"),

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
            case 'D' -> Optional.of(DATA);
            case 'T' -> Optional.of(TRAILER);
            default -> Optional.empty();
        };
    }
}
