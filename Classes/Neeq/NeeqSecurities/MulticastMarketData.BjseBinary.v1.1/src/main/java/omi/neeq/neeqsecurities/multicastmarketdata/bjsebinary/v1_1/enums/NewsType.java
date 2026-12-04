package omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Announcement type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NewsType {

    /**
     * Information Announcement
     */
    INFORMATION_ANNOUNCEMENT((short) 1, "Information Announcement"),

    /**
     * Quoted or listed company information
     */
    LISTED_COMPANY_INFORMATION((short) 2, "Quoted or listed company information"),

    /**
     * Urgent Announcement
     */
    URGENT_ANNOUNCEMENT((short) 3, "Urgent Announcement"),

    /**
     * Securities Company Information
     */
    SECURITIES_COMPANY_INFORMATION((short) 4, "Securities Company Information"),

    /**
     * Other Announcement
     */
    OTHER_ANNOUNCEMENT((short) 5, "Other Announcement"),

    /**
     * Stock Temporary Halt Announcement
     */
    STOCK_TEMPORARY_HALT_ANNOUNCEMENT((short) 6, "Stock Temporary Halt Announcement"),

    /**
     * Bond Temporary Halt Announcement
     */
    BOND_TEMPORARY_HALT_ANNOUNCEMENT((short) 7, "Bond Temporary Halt Announcement");

    private final short wire;

    private final String description;

    NewsType(short wire, String description) {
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
    public static Optional<NewsType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(INFORMATION_ANNOUNCEMENT);
            case 2 -> Optional.of(LISTED_COMPANY_INFORMATION);
            case 3 -> Optional.of(URGENT_ANNOUNCEMENT);
            case 4 -> Optional.of(SECURITIES_COMPANY_INFORMATION);
            case 5 -> Optional.of(OTHER_ANNOUNCEMENT);
            case 6 -> Optional.of(STOCK_TEMPORARY_HALT_ANNOUNCEMENT);
            case 7 -> Optional.of(BOND_TEMPORARY_HALT_ANNOUNCEMENT);
            default -> Optional.empty();
        };
    }
}
