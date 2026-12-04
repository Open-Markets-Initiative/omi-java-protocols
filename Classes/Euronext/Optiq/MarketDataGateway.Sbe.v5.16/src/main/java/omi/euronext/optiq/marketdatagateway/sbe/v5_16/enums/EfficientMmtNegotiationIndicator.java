package omi.euronext.optiq.marketdatagateway.sbe.v5_16.enums;

import java.util.Optional;

/**
 * efficientMMTNegotiationIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtNegotiationIndicator {

    /**
     * NLIQ
     */
    NLIQ('1', "NLIQ"),

    /**
     * OILQ
     */
    OILQ('2', "OILQ"),

    /**
     * PRIC
     */
    PRIC('3', "PRIC"),

    /**
     * ILQD
     */
    ILQD('4', "ILQD"),

    /**
     * SIZE
     */
    SIZE('5', "SIZE"),

    /**
     * ILQD_SIZE
     */
    ILQD_SIZE('6', "ILQD_SIZE"),

    /**
     * Negotiated_Trade
     */
    NEGOTIATED_TRADE('N', "Negotiated_Trade"),

    /**
     * No_Negotiated_Trade
     */
    NO_NEGOTIATED_TRADE('-', "No_Negotiated_Trade"),

    /**
     * efficientMMTNegotiationIndicator
     */
    NO_VALUE('0', "efficientMMTNegotiationIndicator");

    private final char wire;

    private final String description;

    EfficientMmtNegotiationIndicator(char wire, String description) {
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
    public static Optional<EfficientMmtNegotiationIndicator> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(NLIQ);
            case '2' -> Optional.of(OILQ);
            case '3' -> Optional.of(PRIC);
            case '4' -> Optional.of(ILQD);
            case '5' -> Optional.of(SIZE);
            case '6' -> Optional.of(ILQD_SIZE);
            case 'N' -> Optional.of(NEGOTIATED_TRADE);
            case '-' -> Optional.of(NO_NEGOTIATED_TRADE);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
