package omi.flyweights.nyse.amexequities.integratedfeed.xdp.v2_1_g.enums;

/**
 * Reason for the crossing auction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * Market Center Early Opening Auction
     */
    EARLY_OPENING('E'),

    /**
     * Market Center Opening Auction
     */
    OPENING('O'),

    /**
     * Market Center Reopening Auction
     */
    REOPENING('5'),

    /**
     * Market Center Closing Auction
     */
    CLOSING('6');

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
