package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_h.enums;

/**
 * Reason for the crossing auction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * Market Center Early Opening Auction
     */
    MARKET_CENTER_EARLY_OPENING_AUCTION('E'),

    /**
     * Market Center Opening Auction
     */
    MARKET_CENTER_OPENING_AUCTION('O'),

    /**
     * Market Center Reopening Auction
     */
    MARKET_CENTER_REOPENING_AUCTION('5'),

    /**
     * Market Center Closing Auction
     */
    MARKET_CENTER_CLOSING_AUCTION('6');

    private static final CrossType[] BY_WIRE = new CrossType[256];

    static {
        for (CrossType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CrossType(char wire) {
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
    public static CrossType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
