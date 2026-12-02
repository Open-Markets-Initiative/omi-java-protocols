package omi.flyweights.cboe.edgxoptions.auctionfeed.pitch.v1_1_39.enums;

/**
 * B = AIM, S = Solicitation Auction Mechanism, T = Step Up Mechanism (SUM), A = SUM All or None.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionType {

    /**
     * Aim
     */
    AIM('B'),

    /**
     * Solicitation Auction Mechanism
     */
    SOLICITATION_AUCTION_MECHANISM('S'),

    /**
     * Step Up Mechanism Sum
     */
    STEP_UP_MECHANISM_SUM('T'),

    /**
     * Sum All Or None
     */
    SUM_ALL_OR_NONE('A'),

    /**
     * Gth Opening
     */
    GTH_OPENING('G'),

    /**
     * Rth Opening
     */
    RTH_OPENING('O'),

    /**
     * Halt Re Opening
     */
    HALT_RE_OPENING('H'),

    /**
     * Volatility Opening
     */
    VOLATILITY_OPENING('V');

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
