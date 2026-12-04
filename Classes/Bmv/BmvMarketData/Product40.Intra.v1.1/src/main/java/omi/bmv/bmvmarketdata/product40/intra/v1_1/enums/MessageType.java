package omi.bmv.bmvmarketdata.product40.intra.v1_1.enums;

import java.util.Optional;

/**
 * Code identifying the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * It disseminates information on the local and global stock market.
     */
    CATALOG_FOR_INSTRUMENTS_BELONGING_TO_THE_LOCAL_AND_GLOBAL_STOCK_MARKET_MESSAGE(25441, "It disseminates information on the local and global stock market."),

    /**
     * Catalog of instruments that belong to the Debt, Metals and Money market
     */
    CATALOG_OF_INSTRUMENTS_THAT_BELONG_TO_THE_DEBT_METALS_AND_MONEY_MARKET_MESSAGE(25442, "Catalog of instruments that belong to the Debt, Metals and Money market"),

    /**
     * Catalog for instruments belonging to the capital warrants market
     */
    CATALOG_FOR_INSTRUMENTS_BELONGING_TO_THE_CAPITAL_WARRANTS_MARKET_MESSAGE(25443, "Catalog for instruments belonging to the capital warrants market"),

    /**
     * Options, futures and swaps derivatives market instruments catalog
     */
    OPTIONS_FUTURES_AND_SWAPS_DERIVATIVES_MARKET_INSTRUMENTS_CATALOG_MESSAGE(25444, "Options, futures and swaps derivatives market instruments catalog"),

    /**
     * Catalog sent for instruments belonging to capital TRACS
     */
    CATALOG_SENT_FOR_INSTRUMENTS_BELONGING_TO_CAPITAL_TRACS_MESSAGE(25445, "Catalog sent for instruments belonging to capital TRACS"),

    /**
     * Catalog sent for instruments belonging to mutual funds
     */
    CATALOG_SENT_FOR_INSTRUMENTS_BELONGING_TO_MUTUAL_FUNDS_MESSAGE(25446, "Catalog sent for instruments belonging to mutual funds"),

    /**
     * Catalog sent for instruments belonging to the strategy derivative market
     */
    CATALOG_SENT_FOR_INSTRUMENTS_BELONGING_TO_THE_STRATEGY_DERIVATIVE_MARKET_MESSAGE(25447, "Catalog sent for instruments belonging to the strategy derivative market"),

    /**
     * Underlying value on warrants catalog
     */
    UNDERLYING_VALUE_ON_WARRANTS_CATALOG_MESSAGE(25465, "Underlying value on warrants catalog");

    private final int wire;

    private final String description;

    MessageType(int wire, String description) {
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
    public static Optional<MessageType> fromWire(int wire) {
        return switch (wire) {
            case 25441 -> Optional.of(CATALOG_FOR_INSTRUMENTS_BELONGING_TO_THE_LOCAL_AND_GLOBAL_STOCK_MARKET_MESSAGE);
            case 25442 -> Optional.of(CATALOG_OF_INSTRUMENTS_THAT_BELONG_TO_THE_DEBT_METALS_AND_MONEY_MARKET_MESSAGE);
            case 25443 -> Optional.of(CATALOG_FOR_INSTRUMENTS_BELONGING_TO_THE_CAPITAL_WARRANTS_MARKET_MESSAGE);
            case 25444 -> Optional.of(OPTIONS_FUTURES_AND_SWAPS_DERIVATIVES_MARKET_INSTRUMENTS_CATALOG_MESSAGE);
            case 25445 -> Optional.of(CATALOG_SENT_FOR_INSTRUMENTS_BELONGING_TO_CAPITAL_TRACS_MESSAGE);
            case 25446 -> Optional.of(CATALOG_SENT_FOR_INSTRUMENTS_BELONGING_TO_MUTUAL_FUNDS_MESSAGE);
            case 25447 -> Optional.of(CATALOG_SENT_FOR_INSTRUMENTS_BELONGING_TO_THE_STRATEGY_DERIVATIVE_MARKET_MESSAGE);
            case 25465 -> Optional.of(UNDERLYING_VALUE_ON_WARRANTS_CATALOG_MESSAGE);
            default -> Optional.empty();
        };
    }
}
