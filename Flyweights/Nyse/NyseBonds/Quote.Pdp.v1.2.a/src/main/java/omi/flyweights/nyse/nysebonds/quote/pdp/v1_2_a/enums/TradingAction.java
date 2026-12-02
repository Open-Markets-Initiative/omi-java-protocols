package omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.enums;

/**
 * The current state of trading for this bond.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingAction {

    /**
     * Called
     */
    CALLED((short) 1),

    /**
     * Delisted
     */
    DELISTED((short) 2),

    /**
     * Ex Interest
     */
    EX_INTEREST((short) 3),

    /**
     * Missed An Interest Payment
     */
    MISSED_AN_INTEREST_PAYMENT((short) 4),

    /**
     * Bankrupt
     */
    BANKRUPT((short) 5),

    /**
     * Late Filing
     */
    LATE_FILING((short) 6),

    /**
     * Below Listing Standards
     */
    BELOW_LISTING_STANDARDS((short) 7),

    /**
     * Late Filing And Below Listing Standards
     */
    LATE_FILING_AND_BELOW_LISTING_STANDARDS((short) 8),

    /**
     * Bankrupt And Late Filing
     */
    BANKRUPT_AND_LATE_FILING((short) 9),

    /**
     * Bankrupt And Below Listing Standards
     */
    BANKRUPT_AND_BELOW_LISTING_STANDARDS((short) 10),

    /**
     * Bankrupt Below Listing Standards And Late Filing
     */
    BANKRUPT_BELOW_LISTING_STANDARDS_AND_LATE_FILING((short) 11);

    private static final TradingAction[] BY_WIRE = new TradingAction[256];

    static {
        for (TradingAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingAction(short wire) {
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
    public static TradingAction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
