package omi.flyweights.asx.asxsecurities.trade.ouch.v2_0.enums;

/**
 * The deal source is a numeric code that gives information about how the execution took place. The code matches the deal_source_c variable disseminated in the ASX Trade Open Interface. Applicable values for OUCH: 1 = Single series to single series auto-matched during continuous trading. 20 = Single series to single series auto-matched during an auction. 36 = Tailor made combination match. 43 = Combination order matched against outright legs. 44 = Booked transaction resulting from Unintentional Crossing Prevention. 45 = Booked transaction resulting from Unintentional Crossing Prevention during an auction. 46 = Centre Point Preference Matched trade. 47 = Centre Point trade. 48 = Centre Point booked transaction resulting from Unintentional Crossing Prevention. 49 = Reserved for future use. 50 = Block Trade. 51 = Preference Block Trade. 52 = Reserved for future use).
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum DealSource {

    /**
     * Single series to single series auto-matched during continuous trading
     */
    CONTINUOUS_AUTO_MATCH(1),

    /**
     * Single series to single series auto-matched during an auction
     */
    AUCTION_AUTO_MATCH(20),

    /**
     * Tailor made combination match
     */
    TAILOR_MADE_COMBINATION_MATCH(36),

    /**
     * Combination order matched against outright legs
     */
    COMBINATION_ORDER_MATCHED_AGAINST_OUTRIGHT_LEGS(43),

    /**
     * Booked transaction resulting from Unintentional Crossing Prevention
     */
    BOOKED_UCP_TRANSACTION(44),

    /**
     * Booked transaction resulting from Unintentional Crossing Prevention during an auction
     */
    BOOKED_UCP_AUCTION_TRANSACTION(45),

    /**
     * Centre Point Preference Matched trade
     */
    CENTRE_POINT_PREFERENCE_MATCHED_TRADE(46),

    /**
     * Centre Point trade
     */
    CENTRE_POINT_TRADE(47),

    /**
     * Centre Point booked transaction resulting from Unintentional Crossing Prevention
     */
    CENTRE_POINT_BOOKED_UCP(48),

    /**
     * Reserved for future use
     */
    RESERVED_49(49),

    /**
     * Block Trade
     */
    BLOCK_TRADE(50),

    /**
     * Preference Block Trade
     */
    PREFERENCE_BLOCK_TRADE(51),

    /**
     * Reserved for future use
     */
    RESERVED_52(52);

    private static final DealSource[] VALUES = values();

    private final int wire;

    DealSource(int wire) {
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
    public static DealSource get(int wire) {
        for (DealSource value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
