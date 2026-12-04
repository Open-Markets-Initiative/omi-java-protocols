package omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Trade report type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeReportType {

    /**
     * Submit
     */
    SUBMIT((short) 0, "Submit"),

    /**
     * Alleged
     */
    ALLEGED((short) 1, "Alleged"),

    /**
     * Accept
     */
    ACCEPT((short) 2, "Accept"),

    /**
     * Decline
     */
    DECLINE((short) 3, "Decline");

    private final short wire;

    private final String description;

    TradeReportType(short wire, String description) {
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
    public static Optional<TradeReportType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(SUBMIT);
            case 1 -> Optional.of(ALLEGED);
            case 2 -> Optional.of(ACCEPT);
            case 3 -> Optional.of(DECLINE);
            default -> Optional.empty();
        };
    }
}
