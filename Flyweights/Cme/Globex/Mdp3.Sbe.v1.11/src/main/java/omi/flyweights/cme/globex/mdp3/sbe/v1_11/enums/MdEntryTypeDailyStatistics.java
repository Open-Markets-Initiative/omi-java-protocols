package omi.flyweights.cme.globex.mdp3.sbe.v1_11.enums;

/**
 * Market Data entry type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MdEntryTypeDailyStatistics {

    /**
     * Settlement Price
     */
    SETTLEMENT_PRICE('6'),

    /**
     * Cleared Volume
     */
    CLEARED_VOLUME('B'),

    /**
     * Open Interest
     */
    OPEN_INTEREST('C'),

    /**
     * Fixing Price
     */
    FIXING_PRICE('W');

    private static final MdEntryTypeDailyStatistics[] BY_WIRE = new MdEntryTypeDailyStatistics[256];

    static {
        for (MdEntryTypeDailyStatistics value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MdEntryTypeDailyStatistics(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MdEntryTypeDailyStatistics get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
