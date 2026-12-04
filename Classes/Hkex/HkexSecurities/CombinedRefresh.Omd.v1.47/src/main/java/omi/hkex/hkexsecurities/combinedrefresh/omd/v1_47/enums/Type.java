package omi.hkex.hkexsecurities.combinedrefresh.omd.v1_47.enums;

import java.util.Optional;

/**
 * Indicates the type of information contained in the item.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Type {

    /**
     * Broker Number
     */
    BROKER_NUMBER('B', "Broker Number"),

    /**
     * Number Of Spread
     */
    NUMBER_OF_SPREAD('S', "Number Of Spread");

    private final char wire;

    private final String description;

    Type(char wire, String description) {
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
    public static Optional<Type> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BROKER_NUMBER);
            case 'S' -> Optional.of(NUMBER_OF_SPREAD);
            default -> Optional.empty();
        };
    }
}
