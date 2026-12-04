package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums;

/**
 * See Auction Type Field
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionType {

    /**
     * Block Order Auction, initiated and responded to with a New Order
     */
    BLOCK_ORDER_AUCTION('B'),

    /**
     * Complex Exposure Auction, initiated and responded to with a New Order
     */
    COMPLEX_EXPOSURE_AUCTION('E'),

    /**
     * Simple Exposure Order, initiated with a New Order
     */
    SIMPLE_EXPOSURE_ORDER('F'),

    /**
     * Opening Auction, responded to with a New Order
     */
    OPENING_AUCTION('O'),

    /**
     * PIM Auction, initiated with a New Cross Order and responded to with a New Order
     */
    PIM_AUCTION('P'),

    /**
     * Facilitation Auction, initiated with a New Cross Order and responded to with a New Order
     */
    FACILITATION_AUCTION('H'),

    /**
     * Solicitation Auction, initiated with a New Cross Order and responded to with a New Order
     */
    SOLICITATION_AUCTION('S'),

    /**
     * Order is neither an initiation nor a response to an Auction
     */
    NONE('N');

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
