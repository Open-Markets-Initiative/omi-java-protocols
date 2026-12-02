package omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.enums;

/**
 * Auction type. For the NYSE / NYSE MKT, the opening imbalance will have an "M" Auction Type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionType {

    /**
     * Open 4 Am Arca Only
     */
    OPEN_4_AM_ARCA_ONLY('O'),

    /**
     * Market 930 Am
     */
    MARKET_930_AM('M'),

    /**
     * Halt
     */
    HALT('H'),

    /**
     * Closing
     */
    CLOSING('C'),

    /**
     * Regulatory Imbalance
     */
    REGULATORY_IMBALANCE('R');

    private static final AuctionType[] BY_WIRE = new AuctionType[256];

    static {
        for (AuctionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AuctionType(char wire) {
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
    public static AuctionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
