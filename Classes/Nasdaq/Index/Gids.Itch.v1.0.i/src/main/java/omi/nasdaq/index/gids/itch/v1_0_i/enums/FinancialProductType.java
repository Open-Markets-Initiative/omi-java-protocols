package omi.nasdaq.index.gids.itch.v1_0_i.enums;

import java.util.Optional;

/**
 * The financial product code associated with the instrument ID. Refer to Appendix A for allowable values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinancialProductType {

    /**
     * Not Specified
     */
    NOT_SPECIFIED(' ', "Not Specified"),

    /**
     * Index
     */
    INDEX('I', "Index"),

    /**
     * Exchange Traded Fund (ETF)
     */
    EXCHANGE_TRADED_FUND('E', "Exchange Traded Fund (ETF)"),

    /**
     * Exchange Traded Note (ETN)
     */
    EXCHANGE_TRADED_NOTE('N', "Exchange Traded Note (ETN)"),

    /**
     * Exchange Traded Managed Fund (ETMF)
     */
    EXCHANGE_TRADED_MANAGED_FUND('F', "Exchange Traded Managed Fund (ETMF)"),

    /**
     * Settlement
     */
    SETTLEMENT('S', "Settlement"),

    /**
     * Spot
     */
    SPOT('P', "Spot"),

    /**
     * Subordinated product
     */
    SUBORDINATED_PRODUCT('L', "Subordinated product"),

    /**
     * World Currency
     */
    WORLD_CURRENCY('W', "World Currency"),

    /**
     * Alpha Index
     */
    ALPHA_INDEX('A', "Alpha Index");

    private final char wire;

    private final String description;

    FinancialProductType(char wire, String description) {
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
    public static Optional<FinancialProductType> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NOT_SPECIFIED);
            case 'I' -> Optional.of(INDEX);
            case 'E' -> Optional.of(EXCHANGE_TRADED_FUND);
            case 'N' -> Optional.of(EXCHANGE_TRADED_NOTE);
            case 'F' -> Optional.of(EXCHANGE_TRADED_MANAGED_FUND);
            case 'S' -> Optional.of(SETTLEMENT);
            case 'P' -> Optional.of(SPOT);
            case 'L' -> Optional.of(SUBORDINATED_PRODUCT);
            case 'W' -> Optional.of(WORLD_CURRENCY);
            case 'A' -> Optional.of(ALPHA_INDEX);
            default -> Optional.empty();
        };
    }
}
