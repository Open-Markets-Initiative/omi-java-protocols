package omi.flyweights.nasdaq.gemxoptions.cti.itch.v3_0.enums;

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
     * Opening
     */
    OPENING('O'),

    /**
     * Simple Order Solicitation
     */
    SIMPLE_ORDER_SOLICITATION('S'),

    /**
     * Simple Facilitation
     */
    SIMPLE_FACILITATION('F'),

    /**
     * Block
     */
    BLOCK('B'),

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
