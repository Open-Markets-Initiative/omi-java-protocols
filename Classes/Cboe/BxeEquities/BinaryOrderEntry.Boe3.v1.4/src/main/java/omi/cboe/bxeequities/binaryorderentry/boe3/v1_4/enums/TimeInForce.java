package omi.cboe.bxeequities.binaryorderentry.boe3.v1_4.enums;

import java.util.Optional;

/**
 * How long the order is in force
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Day
     */
    DAY('0', "Day"),

    /**
     * GTC
     */
    GTC('1', "GTC"),

    /**
     * At The Open
     */
    AT_THE_OPEN('2', "At The Open"),

    /**
     * Portion not filled immediately is cancelled
     */
    IOC('3', "Portion not filled immediately is cancelled"),

    /**
     * Expires at specified ExpireTime for a specific day
     */
    GTD('6', "Expires at specified ExpireTime for a specific day"),

    /**
     * At The Close
     */
    AT_THE_CLOSE('7', "At The Close"),

    /**
     * Only valid for Periodic Auction or Closing Cross routing
     */
    GOOD_FOR_AUCTION('8', "Only valid for Periodic Auction or Closing Cross routing");

    private final char wire;

    private final String description;

    TimeInForce(char wire, String description) {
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
    public static Optional<TimeInForce> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(DAY);
            case '1' -> Optional.of(GTC);
            case '2' -> Optional.of(AT_THE_OPEN);
            case '3' -> Optional.of(IOC);
            case '6' -> Optional.of(GTD);
            case '7' -> Optional.of(AT_THE_CLOSE);
            case '8' -> Optional.of(GOOD_FOR_AUCTION);
            default -> Optional.empty();
        };
    }
}
