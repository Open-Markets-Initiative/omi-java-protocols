package omi.euronext.optiq.marketdatagateway.sbe.v4_10.enums;

import java.util.Optional;

/**
 * efficientMMTModificationIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtModificationIndicator {

    /**
     * AMND
     */
    AMND('A', "AMND"),

    /**
     * CANC
     */
    CANC('C', "CANC"),

    /**
     * New_Trade
     */
    NEW_TRADE('-', "New_Trade"),

    /**
     * efficientMMTModificationIndicator
     */
    NO_VALUE('0', "efficientMMTModificationIndicator");

    private final char wire;

    private final String description;

    EfficientMmtModificationIndicator(char wire, String description) {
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
    public static Optional<EfficientMmtModificationIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(AMND);
            case 'C' -> Optional.of(CANC);
            case '-' -> Optional.of(NEW_TRADE);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
