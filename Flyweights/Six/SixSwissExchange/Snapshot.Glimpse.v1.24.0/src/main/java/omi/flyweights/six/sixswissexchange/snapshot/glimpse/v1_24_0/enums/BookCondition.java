package omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.enums;

/**
 * Shows the SIX Swiss Exchange book condition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BookCondition {

    /**
     * Delay Auction
     */
    DELAY_AUCTION('D'),

    /**
     * Stop Trading
     */
    STOP_TRADING('H'),

    /**
     * Stop Trading with Non Opening
     */
    STOP_TRADING_WITH_NON_OPENING('J'),

    /**
     * Delay Auction with Non Opening
     */
    DELAY_AUCTION_WITH_NON_OPENING('L'),

    /**
     * Normal trading
     */
    NORMAL_TRADING('N'),

    /**
     * Non-Opening
     */
    NON_OPENING('P'),

    /**
     * "LP Bid only" reason: Instrument is subject to US Withholding Tax according to IRC Section 871(m)
     */
    LP_BID_ONLY_REASON_US_WITHHOLDING_TAX('1'),

    /**
     * "LP Bid only" reason: Issuer has no size (sold-out) and can only buy back the instrument
     */
    LP_BID_ONLY_REASON_ISSUER_SOLD_OUT('2'),

    /**
     * "LP Bid only" reason: Based on the business policy requirements of the issuer
     */
    LP_BID_ONLY_REASON_ISSUER_BUSINESS_POLICY('3'),

    /**
     * "LP Bid only" reason: Issuer offers a successor product which is regarded more attractive for investors
     */
    LP_BID_ONLY_REASON_SUCCESSOR_PRODUCT('4'),

    /**
     * "LP Bid only" reason: Product is worthless
     */
    LP_BID_ONLY_REASON_PRODUCT_WORTHLESS('5');

    private static final BookCondition[] BY_WIRE = new BookCondition[256];

    static {
        for (BookCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BookCondition(char wire) {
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
    public static BookCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
