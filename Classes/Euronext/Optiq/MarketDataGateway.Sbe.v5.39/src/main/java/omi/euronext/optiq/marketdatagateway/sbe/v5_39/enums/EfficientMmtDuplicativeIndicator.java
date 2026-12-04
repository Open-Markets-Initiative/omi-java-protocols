package omi.euronext.optiq.marketdatagateway.sbe.v5_39.enums;

import java.util.Optional;

/**
 * efficientMMTDuplicativeIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtDuplicativeIndicator {

    /**
     * DUPL
     */
    DUPL('1', "DUPL"),

    /**
     * Unique_Trade_Report
     */
    UNIQUE_TRADE_REPORT('-', "Unique_Trade_Report"),

    /**
     * efficientMMTDuplicativeIndicator
     */
    NO_VALUE('0', "efficientMMTDuplicativeIndicator");

    private final char wire;

    private final String description;

    EfficientMmtDuplicativeIndicator(char wire, String description) {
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
    public static Optional<EfficientMmtDuplicativeIndicator> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(DUPL);
            case '-' -> Optional.of(UNIQUE_TRADE_REPORT);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
