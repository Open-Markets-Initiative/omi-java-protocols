package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

import java.util.Optional;

/**
 * Defined the type of auction or exposition.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Type {

    /**
     * Price Improvement Process
     */
    PRICE_IMPROVEMENT_PROCESS((short) 0, "Price Improvement Process"),

    /**
     * Facilitation Crossing Mechanism
     */
    FACILITATION_CROSSING_MECHANISM((short) 1, "Facilitation Crossing Mechanism"),

    /**
     * Solicitation Crossing Mechanism
     */
    SOLICITATION_CROSSING_MECHANISM((short) 2, "Solicitation Crossing Mechanism"),

    /**
     * Exposition
     */
    EXPOSITION((short) 3, "Exposition");

    private final short wire;

    private final String description;

    Type(short wire, String description) {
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
    public static Optional<Type> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(PRICE_IMPROVEMENT_PROCESS);
            case 1 -> Optional.of(FACILITATION_CROSSING_MECHANISM);
            case 2 -> Optional.of(SOLICITATION_CROSSING_MECHANISM);
            case 3 -> Optional.of(EXPOSITION);
            default -> Optional.empty();
        };
    }
}
