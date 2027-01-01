package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums;

/**
 * typeOfMarketAdmission
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfMarketAdmission {

    /**
     * Instruments_traded_on_the_primary_market
     */
    INSTRUMENTS_TRADED_ON_THE_PRIMARY_MARKET('A'),

    /**
     * Instruments_traded_on_the_secondary_market
     */
    INSTRUMENTS_TRADED_ON_THE_SECONDARY_MARKET('B'),

    /**
     * Instruments_traded_on_the_New_Market
     */
    INSTRUMENTS_TRADED_ON_THE_NEW_MARKET('C'),

    /**
     * Non_regulated_market_instruments_traded_on_the_free_market
     */
    NON_REGULATED_MARKET_INSTRUMENTS_TRADED_ON_THE_FREE_MARKET('D'),

    /**
     * Non_regulated_market_Alternext
     */
    NON_REGULATED_MARKET_ALTERNEXT('E'),

    /**
     * Non_listed
     */
    NON_LISTED('F'),

    /**
     * Regulated_Market_Non_equities
     */
    REGULATED_MARKET_NON_EQUITIES('G'),

    /**
     * Regulated_Market_Equities_Segment_A
     */
    REGULATED_MARKET_EQUITIES_SEGMENT_A('H'),

    /**
     * Regulated_Market_Equities_Segment_B
     */
    REGULATED_MARKET_EQUITIES_SEGMENT_B('I'),

    /**
     * Regulated_Market_Equities_Segment_C
     */
    REGULATED_MARKET_EQUITIES_SEGMENT_C('J'),

    /**
     * Regulated_Market_All_securities_Special_Segment
     */
    REGULATED_MARKET_ALL_SECURITIES_SPECIAL_SEGMENT('K'),

    /**
     * Regulated_Market_Equities_Other_instruments
     */
    REGULATED_MARKET_EQUITIES_OTHER_INSTRUMENTS('L'),

    /**
     * OPCVM_SICOMI_non_listed_French_Investment_Funds
     */
    OPCVM_SICOMI_NON_LISTED_FRENCH_INVESTMENT_FUNDS('S'),

    /**
     * Off_Market
     */
    OFF_MARKET('6'),

    /**
     * Gold_Currencies_and_Indices
     */
    GOLD_CURRENCIES_AND_INDICES('7'),

    /**
     * Foreign
     */
    FOREIGN('9'),

    /**
     * typeOfMarketAdmission
     */
    NO_VALUE('0');

    private static final TypeOfMarketAdmission[] BY_WIRE = new TypeOfMarketAdmission[256];

    static {
        for (TypeOfMarketAdmission value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TypeOfMarketAdmission(char wire) {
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
    public static TypeOfMarketAdmission get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
