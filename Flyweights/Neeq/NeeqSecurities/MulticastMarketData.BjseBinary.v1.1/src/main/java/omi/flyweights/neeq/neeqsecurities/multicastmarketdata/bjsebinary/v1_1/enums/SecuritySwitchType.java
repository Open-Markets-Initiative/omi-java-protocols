package omi.flyweights.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.enums;

/**
 * Switch type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SecuritySwitchType {

    /**
     * Applicable to securities eligible for margin buying
     */
    MARGIN_BUY(1),

    /**
     * Applicable to securities eligible for short selling
     */
    SHORT_SELL(2),

    /**
     * Applicable to online issue subscription codes
     */
    SUBSCRIPTION(5),

    /**
     * Applicable to directed issue convertible bonds, delisted company convertible bonds and non-public preferred shares in the conversion period
     */
    CONVERSION(6),

    /**
     * Applicable to corporate bonds, non-public corporate bonds, directed issue convertible bonds and delisted company convertible bonds in the put back period
     */
    PUT_BACK(7),

    /**
     * Applicable to stocks in a tender offer period
     */
    TENDER_OFFER_ACCEPTANCE(14),

    /**
     * Applicable to stocks in a tender offer period
     */
    TENDER_OFFER_WITHDRAWAL(15),

    /**
     * Applicable to non-public preferred shares
     */
    VOTING_RIGHT(22),

    /**
     * Applicable to securities eligible for stock pledged repo
     */
    STOCK_PLEDGED_REPO(23),

    /**
     * Applicable to bonds and other securities supporting market maker quotation
     */
    MARKET_MAKER_QUOTATION(27),

    /**
     * Applicable to corporate bonds, non-public corporate bonds, directed issue convertible bonds and delisted company convertible bonds in the put back cancellation period
     */
    PUT_BACK_CANCELLATION(34);

    private static final SecuritySwitchType[] VALUES = values();

    private final int wire;

    SecuritySwitchType(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SecuritySwitchType get(int wire) {
        for (SecuritySwitchType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
