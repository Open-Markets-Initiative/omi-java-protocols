package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Indicates algorithmic trader
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AlgorithmicTradeIndicator {

    /**
     * Not applicable
     */
    NA((short) 1, "Not applicable"),

    /**
     * Non-algorithmic trade
     */
    NON_ALGORITHMIC_TRADE((short) 2, "Non-algorithmic trade"),

    /**
     * Algorithmic trade
     */
    ALGORITHMIC_TRADE((short) 3, "Algorithmic trade");

    private final short wire;

    private final String description;

    AlgorithmicTradeIndicator(short wire, String description) {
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
    public static Optional<AlgorithmicTradeIndicator> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NA);
            case 2 -> Optional.of(NON_ALGORITHMIC_TRADE);
            case 3 -> Optional.of(ALGORITHMIC_TRADE);
            default -> Optional.empty();
        };
    }
}
