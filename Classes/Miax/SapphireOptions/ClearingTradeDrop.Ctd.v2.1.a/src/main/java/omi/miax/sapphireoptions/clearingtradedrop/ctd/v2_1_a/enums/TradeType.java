package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Trade Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeType {

    /**
     * Automatic execution by the system
     */
    AUTOMATIC('A', "Automatic execution by the system"),

    /**
     * Manual trade that Traders requested Sapphire personnel to enter
     */
    MANUAL('M', "Manual trade that Traders requested Sapphire personnel to enter");

    private final char wire;

    private final String description;

    TradeType(char wire, String description) {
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
    public static Optional<TradeType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(AUTOMATIC);
            case 'M' -> Optional.of(MANUAL);
            default -> Optional.empty();
        };
    }
}
