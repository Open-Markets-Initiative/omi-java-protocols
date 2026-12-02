package omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.enums;

/**
 * Auction Type for trades resulting from an auction. Blank for Manual Trades.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionType {

    /**
     * Simple Order PIXL/PRISM/PIM
     */
    SIMPLE_ORDER_PIXL_PRISM_PIM('P'),

    /**
     * Complex Order PIXL/PIM
     */
    COMPLEX_ORDER_PIXL_PIM('Q'),

    /**
     * Opening
     */
    OPENING('O'),

    /**
     * Complex Order Live Auction (COLA)/ISE Exposure Auction (CAO)
     */
    COMPLEX_ORDER_LIVE_AUCTION('C'),

    /**
     * Complex Opening Auction (PHLX only)
     */
    COMPLEX_OPENING_AUCTION('Z'),

    /**
     * Simple Order Solicitation
     */
    SIMPLE_ORDER_SOLICITATION('S'),

    /**
     * Complex Order Solicitation
     */
    COMPLEX_ORDER_SOLICITATION('R'),

    /**
     * Simple Facilitation
     */
    SIMPLE_FACILITATION('F'),

    /**
     * Complex Facilitation
     */
    COMPLEX_FACILITATION('G'),

    /**
     * Block
     */
    BLOCK('B'),

    /**
     * Flex Auction (PHLX and ISE only)
     */
    FLEX_AUCTION('X'),

    /**
     * Complex Flex Auction (PHLX and ISE only)
     */
    COMPLEX_FLEX_AUCTION('Y'),

    /**
     * No Auction
     */
    NO_AUCTION(' ');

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
