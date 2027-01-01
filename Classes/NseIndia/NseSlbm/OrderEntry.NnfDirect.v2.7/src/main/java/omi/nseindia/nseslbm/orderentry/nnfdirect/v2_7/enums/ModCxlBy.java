package omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

import java.util.Optional;

/**
 * Which person modified or cancelled the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ModCxlBy {

    /**
     * Trader
     */
    TRADER('T', "Trader"),

    /**
     * Branch manager
     */
    BRANCH_MANAGER('B', "Branch manager"),

    /**
     * Corporate manager
     */
    CORPORATE_MANAGER('M', "Corporate manager"),

    /**
     * Control
     */
    CONTROL('C', "Control");

    private final char wire;

    private final String description;

    ModCxlBy(char wire, String description) {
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
    public static Optional<ModCxlBy> fromWire(char wire) {
        return switch (wire) {
            case 'T' -> Optional.of(TRADER);
            case 'B' -> Optional.of(BRANCH_MANAGER);
            case 'M' -> Optional.of(CORPORATE_MANAGER);
            case 'C' -> Optional.of(CONTROL);
            default -> Optional.empty();
        };
    }
}
