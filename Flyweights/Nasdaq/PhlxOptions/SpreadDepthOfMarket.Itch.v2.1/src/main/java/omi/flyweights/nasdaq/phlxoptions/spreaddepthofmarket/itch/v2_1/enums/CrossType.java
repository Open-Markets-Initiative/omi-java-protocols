package omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.enums;

/**
 * Cross Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * Complex Exposure Auction
     */
    COMPLEX_EXPOSURE_AUCTION('E'),

    /**
     * Opening Auction
     */
    OPENING_AUCTION('O'),

    /**
     * Re-opening Auction
     */
    REOPENING_AUCTION('R'),

    /**
     * Price Improvement (PIM) Auction
     */
    PRICE_IMPROVEMENT_PIM_AUCTION('P'),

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
    NONE('N');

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
