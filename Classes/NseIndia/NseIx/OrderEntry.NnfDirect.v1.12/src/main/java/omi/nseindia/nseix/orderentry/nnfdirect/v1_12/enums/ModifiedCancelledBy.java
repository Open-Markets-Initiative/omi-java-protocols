package omi.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

import java.util.Optional;

/**
 * Who modified or cancelled the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ModifiedCancelledBy {

    /**
     * Trader
     */
    TRADER('T', "Trader"),

    /**
     * Branch Manager
     */
    BRANCH_MANAGER('B', "Branch Manager"),

    /**
     * Corporate Manager
     */
    CORPORATE_MANAGER('M', "Corporate Manager"),

    /**
     * Unmatched pre open order cancelled by the exchange
     */
    EXCHANGE('C', "Unmatched pre open order cancelled by the exchange"),

    /**
     * No Value
     */
    NO_VALUE(' ', "No Value");

    private final char wire;

    private final String description;

    ModifiedCancelledBy(char wire, String description) {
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
    public static Optional<ModifiedCancelledBy> fromWire(char wire) {
        return switch (wire) {
            case 'T' -> Optional.of(TRADER);
            case 'B' -> Optional.of(BRANCH_MANAGER);
            case 'M' -> Optional.of(CORPORATE_MANAGER);
            case 'C' -> Optional.of(EXCHANGE);
            case ' ' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
