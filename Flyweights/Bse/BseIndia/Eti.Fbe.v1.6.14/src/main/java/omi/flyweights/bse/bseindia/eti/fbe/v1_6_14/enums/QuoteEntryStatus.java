package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the QuoteEntryStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteEntryStatus {

    /**
     * Accepted with warning
     */
    ACCEPTED((short) 0),

    /**
     * Rejected
     */
    REJECTED((short) 5),

    /**
     * Removed from Market
     */
    REMOVED_AND_REJECTED((short) 6),

    /**
     * Pending
     */
    PENDING((short) 10),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final QuoteEntryStatus[] BY_WIRE = new QuoteEntryStatus[256];

    static {
        for (QuoteEntryStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteEntryStatus(short wire) {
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
    public static QuoteEntryStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
