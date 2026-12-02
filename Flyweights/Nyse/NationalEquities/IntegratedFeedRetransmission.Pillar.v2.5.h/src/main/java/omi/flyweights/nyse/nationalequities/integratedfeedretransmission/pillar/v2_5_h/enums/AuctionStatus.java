package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_h.enums;

/**
 * Indicates whether the auction will run.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AuctionStatus {

    /**
     * Will Run As Always For Open And Close
     */
    WILL_RUN_AS_ALWAYS_FOR_OPEN_AND_CLOSE((short) 0),

    /**
     * Will Run Interest Exists Inside Or At The Collars Or Is Fully Paired Off
     */
    WILL_RUN_INTEREST_EXISTS_INSIDE_OR_AT_THE_COLLARS_OR_IS_FULLY_PAIRED_OFF((short) 1),

    /**
     * Will Not Run Because There Is An Imbalance Through The Collars
     */
    WILL_NOT_RUN_BECAUSE_THERE_IS_AN_IMBALANCE_THROUGH_THE_COLLARS((short) 2),

    /**
     * Will Not Run Will Transition To The Closing Auction Instead
     */
    WILL_NOT_RUN_WILL_TRANSITION_TO_THE_CLOSING_AUCTION_INSTEAD((short) 3);

    private static final AuctionStatus[] BY_WIRE = new AuctionStatus[256];

    static {
        for (AuctionStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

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
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
