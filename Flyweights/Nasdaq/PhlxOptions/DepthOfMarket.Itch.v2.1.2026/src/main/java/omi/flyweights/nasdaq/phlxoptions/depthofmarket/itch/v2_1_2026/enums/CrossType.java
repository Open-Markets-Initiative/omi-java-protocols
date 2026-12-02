package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v2_1_2026.enums;

/**
 * Cross Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * Block Auction
     */
    BLOCK_AUCTION('B'),

    /**
     * Opening Auction
     */
    OPENING_AUCTION('O'),

    /**
     * Re-Opening Auction
     */
    RE_OPENING_AUCTION('R'),

    /**
     * Price Improvement Auction
     */
    PRICE_IMPROVEMENT_AUCTION('P'),

    /**
     * Facilitation
     */
    FACILITATION('C'),

    /**
     * Solicitation
     */
    SOLICITATION('S'),

    /**
     * Flex Auction
     */
    FLEX_AUCTION('X'),

    /**
     * None
     */
    NONE('N'),

    /**
     * Complex Exposure Auction
     */
    COMPLEX_EXPOSURE_AUCTION('E');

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
