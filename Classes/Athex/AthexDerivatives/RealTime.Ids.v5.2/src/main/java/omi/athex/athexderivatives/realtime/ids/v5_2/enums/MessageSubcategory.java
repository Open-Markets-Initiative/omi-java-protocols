package omi.athex.athexderivatives.realtime.ids.v5_2.enums;

import java.util.Optional;

/**
 * Identifies the financial product whose information is conveyed and imposes a second level of categorization upon it. The Ids sends one space when the packet's category is not directly related to a specific financial product
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageSubcategory {

    /**
     * Generic, applicable mainly to category K and P messages
     */
    GENERIC(' ', "Generic, applicable mainly to category K and P messages"),

    /**
     * Bond
     */
    BOND('B', "Bond"),

    /**
     * ETF
     */
    ETF('E', "ETF"),

    /**
     * Stock Index
     */
    STOCK_INDEX('I', "Stock Index"),

    /**
     * ETF Indicative Net Asset Value (INAV)
     */
    ETF_INDICATIVE_NET_ASSET_VALUE('N', "ETF Indicative Net Asset Value (INAV)"),

    /**
     * Stock/Rights
     */
    STOCK_RIGHTS('S', "Stock/Rights"),

    /**
     * Warrant
     */
    WARRANT('W', "Warrant"),

    /**
     * Option
     */
    OPTION('O', "Option"),

    /**
     * Future
     */
    FUTURE('F', "Future"),

    /**
     * Repos
     */
    REPOS('R', "Repos"),

    /**
     * Standard Combinations
     */
    STANDARD_COMBINATIONS('V', "Standard Combinations");

    private final char wire;

    private final String description;

    MessageSubcategory(char wire, String description) {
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
    public static Optional<MessageSubcategory> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(GENERIC);
            case 'B' -> Optional.of(BOND);
            case 'E' -> Optional.of(ETF);
            case 'I' -> Optional.of(STOCK_INDEX);
            case 'N' -> Optional.of(ETF_INDICATIVE_NET_ASSET_VALUE);
            case 'S' -> Optional.of(STOCK_RIGHTS);
            case 'W' -> Optional.of(WARRANT);
            case 'O' -> Optional.of(OPTION);
            case 'F' -> Optional.of(FUTURE);
            case 'R' -> Optional.of(REPOS);
            case 'V' -> Optional.of(STANDARD_COMBINATIONS);
            default -> Optional.empty();
        };
    }
}
