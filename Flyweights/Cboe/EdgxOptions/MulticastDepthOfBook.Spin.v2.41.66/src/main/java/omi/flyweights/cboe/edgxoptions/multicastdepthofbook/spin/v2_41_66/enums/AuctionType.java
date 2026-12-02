package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.spin.v2_41_66.enums;

/**
 * G = GTH Opening (C1 Only), O = RTH Opening (C1 Only), H = Halt Re-Opening, V = Volatility Opening.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionType {

    /**
     * Opening Auction C 1 Only
     */
    OPENING_AUCTION_C1_ONLY('O'),

    /**
     * Closing Auction
     */
    CLOSING_AUCTION('C'),

    /**
     * Gth Opening C 1 Only
     */
    GTH_OPENING_C1_ONLY('G'),

    /**
     * Halt Auction Or Halt Re Opening
     */
    HALT_AUCTION_OR_HALT_RE_OPENING('H'),

    /**
     * Ipo Auction
     */
    IPO_AUCTION('I'),

    /**
     * Cboe Market Close
     */
    CBOE_MARKET_CLOSE('M'),

    /**
     * Volatility Auction Or Volatility Opening
     */
    VOLATILITY_AUCTION_OR_VOLATILITY_OPENING('V'),

    /**
     * Periodic Auction Byx Only
     */
    PERIODIC_AUCTION_BYX_ONLY('P'),

    /**
     * Bats Auction Mechanism Bam Edgx Only Or Aim C 1 Only
     */
    BATS_AUCTION_MECHANISM_BAM_EDGX_ONLY_OR_AIM_C1_ONLY('B'),

    /**
     * Solicitation Auction Mechanism C 1 Only
     */
    SOLICITATION_AUCTION_MECHANISM_C1_ONLY('S'),

    /**
     * Step Up Mechanism Sum
     */
    STEP_UP_MECHANISM_SUM('T'),

    /**
     * Sum All Or None
     */
    SUM_ALL_OR_NONE('A');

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
