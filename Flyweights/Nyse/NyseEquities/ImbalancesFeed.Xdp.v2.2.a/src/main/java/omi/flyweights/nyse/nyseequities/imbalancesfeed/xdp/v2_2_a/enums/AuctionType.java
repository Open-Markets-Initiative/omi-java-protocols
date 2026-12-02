package omi.flyweights.nyse.nyseequities.imbalancesfeed.xdp.v2_2_a.enums;

/**
 * Type of auction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionType {

    /**
     * Early Opening Auction (non-NYSE only)
     */
    EARLY_OPENING('O'),

    /**
     * Core Opening Auction
     */
    CORE_OPENING('M'),

    /**
     * Reopening Auction (Halt resume)
     */
    REOPENING('H'),

    /**
     * Closing Auction
     */
    CLOSING('C'),

    /**
     * Extreme Closing Imbalance (NYSE only)
     */
    EXTREME_CLOSING_IMBALANCE('P'),

    /**
     * Regulatory Closing Imbalance (NYSE only)
     */
    REGULATORY_CLOSING_IMBALANCE('R');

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
