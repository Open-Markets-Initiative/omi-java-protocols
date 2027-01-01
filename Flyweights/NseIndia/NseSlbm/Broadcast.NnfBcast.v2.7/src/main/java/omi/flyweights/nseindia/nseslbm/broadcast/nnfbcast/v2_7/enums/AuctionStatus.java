package omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

/**
 * Status of the auction
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AuctionStatus {

    /**
     * AUCTION_PENDING_APPROVAL
     */
    AUCTION_PENDING_APPROVAL((short) 1),

    /**
     * AUCTION_PENDING
     */
    AUCTION_PENDING((short) 2),

    /**
     * OPEN_COMPETITIOR_PERIOD
     */
    OPEN_COMPETITOR_PERIOD((short) 3),

    /**
     * OPEN_SOLICITOR_PERIOD
     */
    OPEN_SOLICITOR_PERIOD((short) 4),

    /**
     * AUCTION_MATCHING
     */
    AUCTION_MATCHING((short) 5),

    /**
     * AUCTION_FINISHED
     */
    AUCTION_FINISHED((short) 6),

    /**
     * AUCTION_CXLED
     */
    AUCTION_CANCELLED((short) 7);

    private static final AuctionStatus[] VALUES = values();

    private final short wire;

    AuctionStatus(short wire) {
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
    public static AuctionStatus get(short wire) {
        for (AuctionStatus value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
