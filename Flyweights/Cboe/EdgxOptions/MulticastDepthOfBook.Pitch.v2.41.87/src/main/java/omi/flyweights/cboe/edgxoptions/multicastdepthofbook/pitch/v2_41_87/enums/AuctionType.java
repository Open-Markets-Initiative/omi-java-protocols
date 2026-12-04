package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_87.enums;

/**
 * G = GTH Opening (C1 Only), O = RTH Opening (C1 Only), H = Halt Re-Opening, V = Volatility Opening.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionType {

    /**
     * Opening Auction
     */
    OPENING_AUCTION('O'),

    /**
     * Closing Auction
     */
    CLOSING_AUCTION('C'),

    /**
     * Gth Opening
     */
    GTH_OPENING('G'),

    /**
     * Halt Auction
     */
    HALT_AUCTION('H'),

    /**
     * Ipo Auction
     */
    IPO_AUCTION('I'),

    /**
     * Cboe Market Close
     */
    CBOE_MARKET_CLOSE('M'),

    /**
     * Volitility Auction
     */
    VOLITILITY_AUCTION('V'),

    /**
     * Periodic Auction
     */
    PERIODIC_AUCTION('P');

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
