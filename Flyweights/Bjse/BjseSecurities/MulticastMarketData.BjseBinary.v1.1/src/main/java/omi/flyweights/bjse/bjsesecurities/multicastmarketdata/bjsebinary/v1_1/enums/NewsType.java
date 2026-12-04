package omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.enums;

/**
 * Announcement type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NewsType {

    /**
     * Information Announcement
     */
    INFORMATION_ANNOUNCEMENT((short) 1),

    /**
     * Quoted or listed company information
     */
    LISTED_COMPANY_INFORMATION((short) 2),

    /**
     * Urgent Announcement
     */
    URGENT_ANNOUNCEMENT((short) 3),

    /**
     * Securities Company Information
     */
    SECURITIES_COMPANY_INFORMATION((short) 4),

    /**
     * Other Announcement
     */
    OTHER_ANNOUNCEMENT((short) 5),

    /**
     * Stock Temporary Halt Announcement
     */
    STOCK_TEMPORARY_HALT_ANNOUNCEMENT((short) 6),

    /**
     * Bond Temporary Halt Announcement
     */
    BOND_TEMPORARY_HALT_ANNOUNCEMENT((short) 7);

    private static final NewsType[] BY_WIRE = new NewsType[256];

    static {
        for (NewsType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    NewsType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static NewsType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
