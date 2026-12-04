package omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_d.enums;

/**
 * Only applicable when Strategy State is Standard Auction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StrategyAuctionType {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * Initial Improvement Opening
     */
    INITIAL_IMPROVEMENT_OPENING('I'),

    /**
     * Initial Improvement Opening: Book Crossed
     */
    INITIAL_IMPROVEMENT_OPENING_BOOK_CROSSED('Y'),

    /**
     * Upon Receipt Improvement
     */
    UPON_RECEIPT_IMPROVEMENT('U'),

    /**
     * Reevaluation Improvement
     */
    REEVALUATION_IMPROVEMENT('R'),

    /**
     * Reevaluation Improvement: Book Crossed
     */
    REEVALUATION_IMPROVEMENT_BOOK_CROSSED('P'),

    /**
     * Immediate Book Uncrossing
     */
    IMMEDIATE_BOOK_UNCROSSING('C'),

    /**
     * Complex Liquidity Exposure Process (cLEP)
     */
    COMPLEX_LIQUIDITY_EXPOSURE_PROCESS('L'),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*');

    private static final StrategyAuctionType[] BY_WIRE = new StrategyAuctionType[256];

    static {
        for (StrategyAuctionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StrategyAuctionType(char wire) {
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
    public static StrategyAuctionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
