package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Deal source
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DealSource {

    /**
     * Not set or not disseminated.
     */
    NOT_SET((short) 0, "Not set or not disseminated."),

    /**
     * Matched by system automatically.
     */
    MATCHED_BY_SYSTEM_AUTOMATICALLY((short) 1, "Matched by system automatically."),

    /**
     * Matched outside exchange, different brokers, trade report.
     */
    MATCHED_OUTSIDE_EXCHANGE_DIFFERENT_BROKERS((short) 3, "Matched outside exchange, different brokers, trade report."),

    /**
     * Matched outside exchange, one broker, trade report, crossing.
     */
    MATCHED_OUTSIDE_EXCHANGE_ONE_BROKER((short) 5, "Matched outside exchange, one broker, trade report, crossing."),

    /**
     * Standard Combination order matched against another combination order or against a single order by the exchange electronically.
     */
    STANDARD_COMBINATION_MATCHED((short) 7, "Standard Combination order matched against another combination order or against a single order by the exchange electronically."),

    /**
     * Trade matched in an auction.
     */
    TRADE_MATCHED_IN_AN_AUCTION((short) 20, "Trade matched in an auction."),

    /**
     * TMC order matched against another combination order or against a single order by the exchange electronically.
     */
    TMC_ORDER_MATCHED((short) 36, "TMC order matched against another combination order or against a single order by the exchange electronically."),

    /**
     * Booked transaction, resulting from Unintentional Crossing Prevention.
     */
    BOOKED_UNINTENTIONAL_CROSSING_PREVENTION((short) 44, "Booked transaction, resulting from Unintentional Crossing Prevention."),

    /**
     * Booked transaction, resulting from Unintentional Crossing Prevention during an auction.
     */
    BOOKED_UNINTENTIONAL_CROSSING_PREVENTION_AUCTION((short) 45, "Booked transaction, resulting from Unintentional Crossing Prevention during an auction."),

    /**
     * Centre Point Preference Matching.
     */
    CENTRE_POINT_PREFERENCE_MATCHING((short) 46, "Centre Point Preference Matching."),

    /**
     * Executions in Centre Point.
     */
    EXECUTIONS_IN_CENTRE_POINT((short) 47, "Executions in Centre Point."),

    /**
     * Booked transaction in Centre Point, resulting from Unintentional Crossing Prevention.
     */
    BOOKED_CENTRE_POINT_UNINTENTIONAL_CROSSING_PREVENTION((short) 48, "Booked transaction in Centre Point, resulting from Unintentional Crossing Prevention."),

    /**
     * Centre Point Any Price Block Trade.
     */
    CENTRE_POINT_ANY_PRICE_BLOCK_TRADE((short) 50, "Centre Point Any Price Block Trade."),

    /**
     * Preference Centre Point Any Price Block Trade
     */
    PREFERENCE_CENTRE_POINT_ANY_PRICE_BLOCK_TRADE((short) 51, "Preference Centre Point Any Price Block Trade"),

    /**
     * Post Close Auto
     */
    POST_CLOSE_AUTO((short) 90, "Post Close Auto"),

    /**
     * Post Close Booked Transaction
     */
    POST_CLOSE_BOOKED_TRANSACTION((short) 91, "Post Close Booked Transaction");

    private final short wire;

    private final String description;

    DealSource(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<DealSource> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_SET);
            case 1 -> Optional.of(MATCHED_BY_SYSTEM_AUTOMATICALLY);
            case 3 -> Optional.of(MATCHED_OUTSIDE_EXCHANGE_DIFFERENT_BROKERS);
            case 5 -> Optional.of(MATCHED_OUTSIDE_EXCHANGE_ONE_BROKER);
            case 7 -> Optional.of(STANDARD_COMBINATION_MATCHED);
            case 20 -> Optional.of(TRADE_MATCHED_IN_AN_AUCTION);
            case 36 -> Optional.of(TMC_ORDER_MATCHED);
            case 44 -> Optional.of(BOOKED_UNINTENTIONAL_CROSSING_PREVENTION);
            case 45 -> Optional.of(BOOKED_UNINTENTIONAL_CROSSING_PREVENTION_AUCTION);
            case 46 -> Optional.of(CENTRE_POINT_PREFERENCE_MATCHING);
            case 47 -> Optional.of(EXECUTIONS_IN_CENTRE_POINT);
            case 48 -> Optional.of(BOOKED_CENTRE_POINT_UNINTENTIONAL_CROSSING_PREVENTION);
            case 50 -> Optional.of(CENTRE_POINT_ANY_PRICE_BLOCK_TRADE);
            case 51 -> Optional.of(PREFERENCE_CENTRE_POINT_ANY_PRICE_BLOCK_TRADE);
            case 90 -> Optional.of(POST_CLOSE_AUTO);
            case 91 -> Optional.of(POST_CLOSE_BOOKED_TRANSACTION);
            default -> Optional.empty();
        };
    }
}
