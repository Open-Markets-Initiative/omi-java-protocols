package omi.bmv.bmvmarketdata.product22.intra.v1_1.enums;

import java.util.Optional;

/**
 * See the table of Markets Catalog (only used when there is an official recess) on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Market {

    /**
     * Local
     */
    LOCAL('L', "Local"),

    /**
     * Global (Foreign Instruments)
     */
    GLOBAL('G', "Global (Foreign Instruments)"),

    /**
     * Local Debt
     */
    LOCAL_DEBT('D', "Local Debt"),

    /**
     * Global Debt
     */
    GLOBAL_DEBT('F', "Global Debt"),

    /**
     * Money
     */
    MONEY('E', "Money"),

    /**
     * Dollar option market (MA)
     */
    DOLLAR_OPTION_MARKET('M', "Dollar option market (MA)"),

    /**
     * Stock Market (MX)
     */
    STOCK_MARKET('X', "Stock Market (MX)"),

    /**
     * FOREX and rates Market (DV)
     */
    FOREX_AND_RATES_MARKET('V', "FOREX and rates Market (DV)"),

    /**
     * Fixed Income
     */
    FIXED_INCOME('J', "Fixed Income"),

    /**
     * Variable Income
     */
    VARIABLE_INCOME('B', "Variable Income"),

    /**
     * Metals
     */
    METALS('T', "Metals"),

    /**
     * Mutual Funds
     */
    MUTUAL_FUNDS('I', "Mutual Funds"),

    /**
     * Warrants
     */
    WARRANTS('W', "Warrants"),

    /**
     * Empty/Blank
     */
    ALL_MARKETS(' ', "Empty/Blank");

    private final char wire;

    private final String description;

    Market(char wire, String description) {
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
    public static Optional<Market> fromWire(char wire) {
        return switch (wire) {
            case 'L' -> Optional.of(LOCAL);
            case 'G' -> Optional.of(GLOBAL);
            case 'D' -> Optional.of(LOCAL_DEBT);
            case 'F' -> Optional.of(GLOBAL_DEBT);
            case 'E' -> Optional.of(MONEY);
            case 'M' -> Optional.of(DOLLAR_OPTION_MARKET);
            case 'X' -> Optional.of(STOCK_MARKET);
            case 'V' -> Optional.of(FOREX_AND_RATES_MARKET);
            case 'J' -> Optional.of(FIXED_INCOME);
            case 'B' -> Optional.of(VARIABLE_INCOME);
            case 'T' -> Optional.of(METALS);
            case 'I' -> Optional.of(MUTUAL_FUNDS);
            case 'W' -> Optional.of(WARRANTS);
            case ' ' -> Optional.of(ALL_MARKETS);
            default -> Optional.empty();
        };
    }
}
