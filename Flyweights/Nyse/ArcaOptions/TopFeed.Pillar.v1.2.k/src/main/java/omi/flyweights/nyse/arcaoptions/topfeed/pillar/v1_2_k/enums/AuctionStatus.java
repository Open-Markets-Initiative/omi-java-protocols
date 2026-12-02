package omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.enums;

/**
 * Indicates whether the auction will run
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AuctionStatus {

    /**
     * Will Run As Usual
     */
    WILL_RUN_AS_USUAL((short) 0),

    /**
     * Auction Will Not Run Because Legal Width Quote Does Not Exist
     */
    AUCTION_WILL_NOT_RUN_BECAUSE_LEGAL_WIDTH_QUOTE_DOES_NOT_EXIST((short) 4),

    /**
     * Auction Will Not Run Because Market Maker Quote Is Not Received
     */
    AUCTION_WILL_NOT_RUN_BECAUSE_MARKET_MAKER_QUOTE_IS_NOT_RECEIVED((short) 5);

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
