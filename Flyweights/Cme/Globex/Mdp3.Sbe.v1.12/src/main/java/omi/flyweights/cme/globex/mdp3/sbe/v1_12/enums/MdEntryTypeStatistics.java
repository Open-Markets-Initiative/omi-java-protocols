package omi.flyweights.cme.globex.mdp3.sbe.v1_12.enums;

/**
 * Market Data entry type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MdEntryTypeStatistics {

    /**
     * Open Price
     */
    OPEN_PRICE('4'),

    /**
     * High Trade
     */
    HIGH_TRADE('7'),

    /**
     * Low Trade
     */
    LOW_TRADE('8'),

    /**
     * Trading Session Volume Weighted Average Price
     */
    VWAP('9'),

    /**
     * Highest Bid
     */
    HIGHEST_BID('N'),

    /**
     * Lowest Offer
     */
    LOWEST_OFFER('O');

    private static final MdEntryTypeStatistics[] BY_WIRE = new MdEntryTypeStatistics[256];

    static {
        for (MdEntryTypeStatistics value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MdEntryTypeStatistics(char wire) {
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
    public static MdEntryTypeStatistics get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
