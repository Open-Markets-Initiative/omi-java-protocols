package omi.euronext.optiq.marketdatagateway.sbe.v5_39.enums;

import java.util.Optional;

/**
 * typeOfMarketAdmission
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfMarketAdmission {

    /**
     * Instruments_traded_on_the_primary_market
     */
    INSTRUMENTS_TRADED_ON_THE_PRIMARY_MARKET('A', "Instruments_traded_on_the_primary_market"),

    /**
     * Instruments_traded_on_the_secondary_market
     */
    INSTRUMENTS_TRADED_ON_THE_SECONDARY_MARKET('B', "Instruments_traded_on_the_secondary_market"),

    /**
     * Instruments_traded_on_the_New_Market
     */
    INSTRUMENTS_TRADED_ON_THE_NEW_MARKET('C', "Instruments_traded_on_the_New_Market"),

    /**
     * Non_regulated_market_instruments_traded_on_the_free_market
     */
    NON_REGULATED_MARKET_INSTRUMENTS_TRADED_ON_THE_FREE_MARKET('D', "Non_regulated_market_instruments_traded_on_the_free_market"),

    /**
     * Non_regulated_market_Alternext
     */
    NON_REGULATED_MARKET_ALTERNEXT('E', "Non_regulated_market_Alternext"),

    /**
     * Non_listed
     */
    NON_LISTED('F', "Non_listed"),

    /**
     * Regulated_Market_Non_equities
     */
    REGULATED_MARKET_NON_EQUITIES('G', "Regulated_Market_Non_equities"),

    /**
     * Regulated_Market_Equities_Segment_A
     */
    REGULATED_MARKET_EQUITIES_SEGMENT_A('H', "Regulated_Market_Equities_Segment_A"),

    /**
     * Regulated_Market_Equities_Segment_B
     */
    REGULATED_MARKET_EQUITIES_SEGMENT_B('I', "Regulated_Market_Equities_Segment_B"),

    /**
     * Regulated_Market_Equities_Segment_C
     */
    REGULATED_MARKET_EQUITIES_SEGMENT_C('J', "Regulated_Market_Equities_Segment_C"),

    /**
     * Regulated_Market_All_securities_Special_Segment
     */
    REGULATED_MARKET_ALL_SECURITIES_SPECIAL_SEGMENT('K', "Regulated_Market_All_securities_Special_Segment"),

    /**
     * Regulated_Market_Equities_Other_instruments
     */
    REGULATED_MARKET_EQUITIES_OTHER_INSTRUMENTS('L', "Regulated_Market_Equities_Other_instruments"),

    /**
     * OPCVM_SICOMI_non_listed_French_Investment_Funds
     */
    OPCVM_SICOMI_NON_LISTED_FRENCH_INVESTMENT_FUNDS('S', "OPCVM_SICOMI_non_listed_French_Investment_Funds"),

    /**
     * Off_Market
     */
    OFF_MARKET('6', "Off_Market"),

    /**
     * Gold_Currencies_and_Indices
     */
    GOLD_CURRENCIES_AND_INDICES('7', "Gold_Currencies_and_Indices"),

    /**
     * Foreign
     */
    FOREIGN('9', "Foreign"),

    /**
     * typeOfMarketAdmission
     */
    NO_VALUE('0', "typeOfMarketAdmission");

    private final char wire;

    private final String description;

    TypeOfMarketAdmission(char wire, String description) {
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
    public static Optional<TypeOfMarketAdmission> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(INSTRUMENTS_TRADED_ON_THE_PRIMARY_MARKET);
            case 'B' -> Optional.of(INSTRUMENTS_TRADED_ON_THE_SECONDARY_MARKET);
            case 'C' -> Optional.of(INSTRUMENTS_TRADED_ON_THE_NEW_MARKET);
            case 'D' -> Optional.of(NON_REGULATED_MARKET_INSTRUMENTS_TRADED_ON_THE_FREE_MARKET);
            case 'E' -> Optional.of(NON_REGULATED_MARKET_ALTERNEXT);
            case 'F' -> Optional.of(NON_LISTED);
            case 'G' -> Optional.of(REGULATED_MARKET_NON_EQUITIES);
            case 'H' -> Optional.of(REGULATED_MARKET_EQUITIES_SEGMENT_A);
            case 'I' -> Optional.of(REGULATED_MARKET_EQUITIES_SEGMENT_B);
            case 'J' -> Optional.of(REGULATED_MARKET_EQUITIES_SEGMENT_C);
            case 'K' -> Optional.of(REGULATED_MARKET_ALL_SECURITIES_SPECIAL_SEGMENT);
            case 'L' -> Optional.of(REGULATED_MARKET_EQUITIES_OTHER_INSTRUMENTS);
            case 'S' -> Optional.of(OPCVM_SICOMI_NON_LISTED_FRENCH_INVESTMENT_FUNDS);
            case '6' -> Optional.of(OFF_MARKET);
            case '7' -> Optional.of(GOLD_CURRENCIES_AND_INDICES);
            case '9' -> Optional.of(FOREIGN);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
