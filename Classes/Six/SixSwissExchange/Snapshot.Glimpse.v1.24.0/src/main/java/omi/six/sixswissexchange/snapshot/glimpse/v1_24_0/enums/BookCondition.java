package omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.enums;

import java.util.Optional;

/**
 * Shows the SIX Swiss Exchange book condition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BookCondition {

    /**
     * Delay Auction
     */
    DELAY_AUCTION('D', "Delay Auction"),

    /**
     * Stop Trading
     */
    STOP_TRADING('H', "Stop Trading"),

    /**
     * Stop Trading with Non Opening
     */
    STOP_TRADING_WITH_NON_OPENING('J', "Stop Trading with Non Opening"),

    /**
     * Delay Auction with Non Opening
     */
    DELAY_AUCTION_WITH_NON_OPENING('L', "Delay Auction with Non Opening"),

    /**
     * Normal trading
     */
    NORMAL_TRADING('N', "Normal trading"),

    /**
     * Non-Opening
     */
    NON_OPENING('P', "Non-Opening"),

    /**
     * "LP Bid only" reason: Instrument is subject to US Withholding Tax according to IRC Section 871(m)
     */
    LP_BID_ONLY_REASON_US_WITHHOLDING_TAX('1', "\"LP Bid only\" reason: Instrument is subject to US Withholding Tax according to IRC Section 871(m)"),

    /**
     * "LP Bid only" reason: Issuer has no size (sold-out) and can only buy back the instrument
     */
    LP_BID_ONLY_REASON_ISSUER_SOLD_OUT('2', "\"LP Bid only\" reason: Issuer has no size (sold-out) and can only buy back the instrument"),

    /**
     * "LP Bid only" reason: Based on the business policy requirements of the issuer
     */
    LP_BID_ONLY_REASON_ISSUER_BUSINESS_POLICY('3', "\"LP Bid only\" reason: Based on the business policy requirements of the issuer"),

    /**
     * "LP Bid only" reason: Issuer offers a successor product which is regarded more attractive for investors
     */
    LP_BID_ONLY_REASON_SUCCESSOR_PRODUCT('4', "\"LP Bid only\" reason: Issuer offers a successor product which is regarded more attractive for investors"),

    /**
     * "LP Bid only" reason: Product is worthless
     */
    LP_BID_ONLY_REASON_PRODUCT_WORTHLESS('5', "\"LP Bid only\" reason: Product is worthless");

    private final char wire;

    private final String description;

    BookCondition(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<BookCondition> fromWire(char wire) {
        return switch (wire) {
            case 'D' -> Optional.of(DELAY_AUCTION);
            case 'H' -> Optional.of(STOP_TRADING);
            case 'J' -> Optional.of(STOP_TRADING_WITH_NON_OPENING);
            case 'L' -> Optional.of(DELAY_AUCTION_WITH_NON_OPENING);
            case 'N' -> Optional.of(NORMAL_TRADING);
            case 'P' -> Optional.of(NON_OPENING);
            case '1' -> Optional.of(LP_BID_ONLY_REASON_US_WITHHOLDING_TAX);
            case '2' -> Optional.of(LP_BID_ONLY_REASON_ISSUER_SOLD_OUT);
            case '3' -> Optional.of(LP_BID_ONLY_REASON_ISSUER_BUSINESS_POLICY);
            case '4' -> Optional.of(LP_BID_ONLY_REASON_SUCCESSOR_PRODUCT);
            case '5' -> Optional.of(LP_BID_ONLY_REASON_PRODUCT_WORTHLESS);
            default -> Optional.empty();
        };
    }
}
