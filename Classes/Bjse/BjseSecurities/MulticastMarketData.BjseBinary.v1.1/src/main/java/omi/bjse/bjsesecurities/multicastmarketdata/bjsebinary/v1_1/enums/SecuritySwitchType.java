package omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Switch type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SecuritySwitchType {

    /**
     * Applicable to securities eligible for margin buying
     */
    MARGIN_BUY(1, "Applicable to securities eligible for margin buying"),

    /**
     * Applicable to securities eligible for short selling
     */
    SHORT_SELL(2, "Applicable to securities eligible for short selling"),

    /**
     * Applicable to online issue subscription codes
     */
    SUBSCRIPTION(5, "Applicable to online issue subscription codes"),

    /**
     * Applicable to directed issue convertible bonds, delisted company convertible bonds and non-public preferred shares in the conversion period
     */
    CONVERSION(6, "Applicable to directed issue convertible bonds, delisted company convertible bonds and non-public preferred shares in the conversion period"),

    /**
     * Applicable to corporate bonds, non-public corporate bonds, directed issue convertible bonds and delisted company convertible bonds in the put back period
     */
    PUT_BACK(7, "Applicable to corporate bonds, non-public corporate bonds, directed issue convertible bonds and delisted company convertible bonds in the put back period"),

    /**
     * Applicable to stocks in a tender offer period
     */
    TENDER_OFFER_ACCEPTANCE(14, "Applicable to stocks in a tender offer period"),

    /**
     * Applicable to stocks in a tender offer period
     */
    TENDER_OFFER_WITHDRAWAL(15, "Applicable to stocks in a tender offer period"),

    /**
     * Applicable to non-public preferred shares
     */
    VOTING_RIGHT(22, "Applicable to non-public preferred shares"),

    /**
     * Applicable to securities eligible for stock pledged repo
     */
    STOCK_PLEDGED_REPO(23, "Applicable to securities eligible for stock pledged repo"),

    /**
     * Applicable to bonds and other securities supporting market maker quotation
     */
    MARKET_MAKER_QUOTATION(27, "Applicable to bonds and other securities supporting market maker quotation"),

    /**
     * Applicable to corporate bonds, non-public corporate bonds, directed issue convertible bonds and delisted company convertible bonds in the put back cancellation period
     */
    PUT_BACK_CANCELLATION(34, "Applicable to corporate bonds, non-public corporate bonds, directed issue convertible bonds and delisted company convertible bonds in the put back cancellation period");

    private final int wire;

    private final String description;

    SecuritySwitchType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<SecuritySwitchType> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(MARGIN_BUY);
            case 2 -> Optional.of(SHORT_SELL);
            case 5 -> Optional.of(SUBSCRIPTION);
            case 6 -> Optional.of(CONVERSION);
            case 7 -> Optional.of(PUT_BACK);
            case 14 -> Optional.of(TENDER_OFFER_ACCEPTANCE);
            case 15 -> Optional.of(TENDER_OFFER_WITHDRAWAL);
            case 22 -> Optional.of(VOTING_RIGHT);
            case 23 -> Optional.of(STOCK_PLEDGED_REPO);
            case 27 -> Optional.of(MARKET_MAKER_QUOTATION);
            case 34 -> Optional.of(PUT_BACK_CANCELLATION);
            default -> Optional.empty();
        };
    }
}
