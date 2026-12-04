package omi.flyweights.nasdaq.iseoptions.quoting.sqf.v9_0.enums;

/**
 * Auction Type Field
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionType {

    /**
     * Block Order Auction
     */
    BLOCK_ORDER_AUCTION('B'),

    /**
     * Combo Exposure Auction (aka COLA)
     */
    COMBO_EXPOSURE_AUCTION('C'),

    /**
     * Order Exposure
     */
    ORDER_EXPOSURE('I'),

    /**
     * Opening Auction
     */
    OPENING_AUCTION('O'),

    /**
     * Flex Auction
     */
    FLEX_AUCTION('X'),

    /**
     * PIM Auction (PIXL)
     */
    PIM_AUCTION('P'),

    /**
     * Facilitation Auction
     */
    FACILITATION_AUCTION('H'),

    /**
     * Solicitation Auction
     */
    SOLICITATION_AUCTION('S');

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
