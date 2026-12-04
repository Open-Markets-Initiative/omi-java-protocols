package omi.asx.asxsecurities.trade.ouch.v2_0.enums;

import java.util.Optional;

/**
 * The deal source is a numeric code that gives information about how the execution took place. The code matches the deal_source_c variable disseminated in the ASX Trade Open Interface. Applicable values for OUCH: 1 = Single series to single series auto-matched during continuous trading. 20 = Single series to single series auto-matched during an auction. 36 = Tailor made combination match. 43 = Combination order matched against outright legs. 44 = Booked transaction resulting from Unintentional Crossing Prevention. 45 = Booked transaction resulting from Unintentional Crossing Prevention during an auction. 46 = Centre Point Preference Matched trade. 47 = Centre Point trade. 48 = Centre Point booked transaction resulting from Unintentional Crossing Prevention. 49 = Reserved for future use. 50 = Block Trade. 51 = Preference Block Trade. 52 = Reserved for future use).
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum DealSource {

    /**
     * Single series to single series auto-matched during continuous trading
     */
    CONTINUOUS_AUTO_MATCH(1, "Single series to single series auto-matched during continuous trading"),

    /**
     * Single series to single series auto-matched during an auction
     */
    AUCTION_AUTO_MATCH(20, "Single series to single series auto-matched during an auction"),

    /**
     * Tailor made combination match
     */
    TAILOR_MADE_COMBINATION_MATCH(36, "Tailor made combination match"),

    /**
     * Combination order matched against outright legs
     */
    COMBINATION_ORDER_MATCHED_AGAINST_OUTRIGHT_LEGS(43, "Combination order matched against outright legs"),

    /**
     * Booked transaction resulting from Unintentional Crossing Prevention
     */
    BOOKED_UCP_TRANSACTION(44, "Booked transaction resulting from Unintentional Crossing Prevention"),

    /**
     * Booked transaction resulting from Unintentional Crossing Prevention during an auction
     */
    BOOKED_UCP_AUCTION_TRANSACTION(45, "Booked transaction resulting from Unintentional Crossing Prevention during an auction"),

    /**
     * Centre Point Preference Matched trade
     */
    CENTRE_POINT_PREFERENCE_MATCHED_TRADE(46, "Centre Point Preference Matched trade"),

    /**
     * Centre Point trade
     */
    CENTRE_POINT_TRADE(47, "Centre Point trade"),

    /**
     * Centre Point booked transaction resulting from Unintentional Crossing Prevention
     */
    CENTRE_POINT_BOOKED_UCP(48, "Centre Point booked transaction resulting from Unintentional Crossing Prevention"),

    /**
     * Reserved for future use
     */
    RESERVED_49(49, "Reserved for future use"),

    /**
     * Block Trade
     */
    BLOCK_TRADE(50, "Block Trade"),

    /**
     * Preference Block Trade
     */
    PREFERENCE_BLOCK_TRADE(51, "Preference Block Trade"),

    /**
     * Reserved for future use
     */
    RESERVED_52(52, "Reserved for future use");

    private final int wire;

    private final String description;

    DealSource(int wire, String description) {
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
    public static Optional<DealSource> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(CONTINUOUS_AUTO_MATCH);
            case 20 -> Optional.of(AUCTION_AUTO_MATCH);
            case 36 -> Optional.of(TAILOR_MADE_COMBINATION_MATCH);
            case 43 -> Optional.of(COMBINATION_ORDER_MATCHED_AGAINST_OUTRIGHT_LEGS);
            case 44 -> Optional.of(BOOKED_UCP_TRANSACTION);
            case 45 -> Optional.of(BOOKED_UCP_AUCTION_TRANSACTION);
            case 46 -> Optional.of(CENTRE_POINT_PREFERENCE_MATCHED_TRADE);
            case 47 -> Optional.of(CENTRE_POINT_TRADE);
            case 48 -> Optional.of(CENTRE_POINT_BOOKED_UCP);
            case 49 -> Optional.of(RESERVED_49);
            case 50 -> Optional.of(BLOCK_TRADE);
            case 51 -> Optional.of(PREFERENCE_BLOCK_TRADE);
            case 52 -> Optional.of(RESERVED_52);
            default -> Optional.empty();
        };
    }
}
