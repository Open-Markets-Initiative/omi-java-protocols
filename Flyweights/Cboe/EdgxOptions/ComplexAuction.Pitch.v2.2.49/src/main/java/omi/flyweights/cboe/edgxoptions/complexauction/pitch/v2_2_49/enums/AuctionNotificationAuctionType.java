package omi.flyweights.cboe.edgxoptions.complexauction.pitch.v2_2_49.enums;

/**
 * C = Complex Order Auction (COA) (or Stop Complex Order Auction (SCOA) effective 01/25/27), S = Complex Solicitation Auction Mechanism, B = Complex AIM, O = COA All or None.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionNotificationAuctionType {

    /**
     * Complex Order Auction Coa Or Stop Complex Order Auction Scoa Effective 012527
     */
    COMPLEX_ORDER_AUCTION_COA_OR_STOP_COMPLEX_ORDER_AUCTION_SCOA_EFFECTIVE_012527('C'),

    /**
     * Complex Solicitation Auction Mechanism
     */
    COMPLEX_SOLICITATION_AUCTION_MECHANISM('S'),

    /**
     * Complex Aim
     */
    COMPLEX_AIM('B'),

    /**
     * Coa All Or None
     */
    COA_ALL_OR_NONE('O');

    private static final AuctionNotificationAuctionType[] BY_WIRE = new AuctionNotificationAuctionType[256];

    static {
        for (AuctionNotificationAuctionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AuctionNotificationAuctionType(char wire) {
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
    public static AuctionNotificationAuctionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
