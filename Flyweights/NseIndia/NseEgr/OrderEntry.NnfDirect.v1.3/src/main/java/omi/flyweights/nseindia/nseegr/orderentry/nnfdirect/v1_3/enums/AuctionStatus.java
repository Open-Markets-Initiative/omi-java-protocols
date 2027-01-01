package omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.enums;

/**
 * Status of the auction
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AuctionStatus {

    /**
     * The auction was initiated by a trader and is pending approval
     */
    AUCTION_PENDING_APPROVAL((short) 1),

    /**
     * An auction in the security is already going on, so this one is pending
     */
    AUCTION_PENDING((short) 2),

    /**
     * The auction has been initiated
     */
    OPEN_COMPETITOR_PERIOD((short) 3),

    /**
     * The auction has entered its solicitor period
     */
    OPEN_SOLICITOR_PERIOD((short) 4),

    /**
     * The solicitor period has ended and auction orders are matching
     */
    AUCTION_MATCHING((short) 5),

    /**
     * Matching is done and auction trades are generated
     */
    AUCTION_FINISHED((short) 6),

    /**
     * The auction was cancelled by Nse Control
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
