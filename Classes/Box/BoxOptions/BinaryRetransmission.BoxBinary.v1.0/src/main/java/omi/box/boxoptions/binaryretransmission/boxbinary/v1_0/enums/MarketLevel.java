package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

import java.util.Optional;

/**
 * Market Depth Levels
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketLevel {

    /**
     * Public Customer Presence At Level 1
     */
    PUBLIC_CUSTOMER_PRESENCE_AT_LEVEL_1((short) 0, "Public Customer Presence At Level 1"),

    /**
     * Level 1
     */
    LEVEL_1((short) 1, "Level 1"),

    /**
     * Level 2
     */
    LEVEL_2((short) 2, "Level 2"),

    /**
     * Level 3
     */
    LEVEL_3((short) 3, "Level 3"),

    /**
     * Level 4
     */
    LEVEL_4((short) 4, "Level 4"),

    /**
     * Level 5
     */
    LEVEL_5((short) 5, "Level 5"),

    /**
     * Implied Or Legging
     */
    IMPLIED_OR_LEGGING((short) 6, "Implied Or Legging");

    private final short wire;

    private final String description;

    MarketLevel(short wire, String description) {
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
    public static Optional<MarketLevel> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(PUBLIC_CUSTOMER_PRESENCE_AT_LEVEL_1);
            case 1 -> Optional.of(LEVEL_1);
            case 2 -> Optional.of(LEVEL_2);
            case 3 -> Optional.of(LEVEL_3);
            case 4 -> Optional.of(LEVEL_4);
            case 5 -> Optional.of(LEVEL_5);
            case 6 -> Optional.of(IMPLIED_OR_LEGGING);
            default -> Optional.empty();
        };
    }
}
