package omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.enums;

import java.util.Optional;

/**
 * Information Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InfoType {

    /**
     * Not Specified
     */
    NOT_SPECIFIED((short) 0, "Not Specified"),

    /**
     * Company Announcement
     */
    COMPANY_ANNOUNCEMENT((short) 1, "Company Announcement"),

    /**
     * Market Message
     */
    MARKET_MESSAGE((short) 2, "Market Message"),

    /**
     * Static Line
     */
    STATIC_LINE((short) 3, "Static Line"),

    /**
     * Notice Received
     */
    NOTICE_RECEIVED((short) 4, "Notice Received");

    private final short wire;

    private final String description;

    InfoType(short wire, String description) {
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
    public static Optional<InfoType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_SPECIFIED);
            case 1 -> Optional.of(COMPANY_ANNOUNCEMENT);
            case 2 -> Optional.of(MARKET_MESSAGE);
            case 3 -> Optional.of(STATIC_LINE);
            case 4 -> Optional.of(NOTICE_RECEIVED);
            default -> Optional.empty();
        };
    }
}
