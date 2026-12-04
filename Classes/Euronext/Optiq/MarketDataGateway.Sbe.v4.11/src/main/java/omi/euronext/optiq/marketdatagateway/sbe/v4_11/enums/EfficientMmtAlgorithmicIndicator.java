package omi.euronext.optiq.marketdatagateway.sbe.v4_11.enums;

import java.util.Optional;

/**
 * efficientMMTAlgorithmicIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtAlgorithmicIndicator {

    /**
     * ALGO
     */
    ALGO('H', "ALGO"),

    /**
     * No_Algorithmic_Trade
     */
    NO_ALGORITHMIC_TRADE('-', "No_Algorithmic_Trade"),

    /**
     * efficientMMTAlgorithmicIndicator
     */
    NO_VALUE('0', "efficientMMTAlgorithmicIndicator");

    private final char wire;

    private final String description;

    EfficientMmtAlgorithmicIndicator(char wire, String description) {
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
    public static Optional<EfficientMmtAlgorithmicIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'H' -> Optional.of(ALGO);
            case '-' -> Optional.of(NO_ALGORITHMIC_TRADE);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
