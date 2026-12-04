package omi.bmv.bmvmarketdata.product20.intra.v1_1.enums;

import java.util.Optional;

/**
 * L-Long leg C-Short leg X-Forwards chain leg P-Indicates if its parent strategy ""-Fact not generated from a strategy
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegType {

    /**
     * Long Leg
     */
    LONG_LEG('L', "Long Leg"),

    /**
     * Short Leg
     */
    SHORT_LEG('C', "Short Leg"),

    /**
     * Forwards Chain Leg
     */
    FORWARDS_CHAIN_LEG('X', "Forwards Chain Leg"),

    /**
     * Indicates if its parent strategy
     */
    PARENT_STRATEGY('P', "Indicates if its parent strategy"),

    /**
     * "" - Fact not generated from a strategy
     */
    NOT_GENERATED_FROM_A_STRATEGY(' ', "\"\" - Fact not generated from a strategy");

    private final char wire;

    private final String description;

    LegType(char wire, String description) {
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
    public static Optional<LegType> fromWire(char wire) {
        return switch (wire) {
            case 'L' -> Optional.of(LONG_LEG);
            case 'C' -> Optional.of(SHORT_LEG);
            case 'X' -> Optional.of(FORWARDS_CHAIN_LEG);
            case 'P' -> Optional.of(PARENT_STRATEGY);
            case ' ' -> Optional.of(NOT_GENERATED_FROM_A_STRATEGY);
            default -> Optional.empty();
        };
    }
}
