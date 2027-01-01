package omi.euronext.optiq.marketdatagateway.sbe.v4_10.enums;

import java.util.Optional;

/**
 * efficientMMTTransactionCategory
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtTransactionCategory {

    /**
     * Dark_Trade
     */
    DARK_TRADE('D', "Dark_Trade"),

    /**
     * RPRI
     */
    RPRI('R', "RPRI"),

    /**
     * XFPH
     */
    XFPH('Y', "XFPH"),

    /**
     * TPAC
     */
    TPAC('Z', "TPAC"),

    /**
     * None_apply
     */
    NONE_APPLY('-', "None_apply"),

    /**
     * efficientMMTTransactionCategory
     */
    NO_VALUE('0', "efficientMMTTransactionCategory");

    private final char wire;

    private final String description;

    EfficientMmtTransactionCategory(char wire, String description) {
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
    public static Optional<EfficientMmtTransactionCategory> fromWire(char wire) {
        return switch (wire) {
            case 'D' -> Optional.of(DARK_TRADE);
            case 'R' -> Optional.of(RPRI);
            case 'Y' -> Optional.of(XFPH);
            case 'Z' -> Optional.of(TPAC);
            case '-' -> Optional.of(NONE_APPLY);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
