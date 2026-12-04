package omi.sse.ssesecurities.mdgw.is120.v0_63.enums;

import java.util.Optional;

/**
 * Competitive bidding declaration method
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Bidexecinsttype {

    /**
     * Single winning entity
     */
    SINGLE_WINNING_ENTITY((short) 1, "Single winning entity"),

    /**
     * Multiple winning entities at a single price
     */
    MULTIPLE_WINNING_ENTITIES_AT_A_SINGLE_PRICE((short) 2, "Multiple winning entities at a single price"),

    /**
     * Multiple winning entities at multiple prices
     */
    MULTIPLE_WINNING_ENTITIES_AT_MULTIPLE_PRICES((short) 3, "Multiple winning entities at multiple prices");

    private final short wire;

    private final String description;

    Bidexecinsttype(short wire, String description) {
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
    public static Optional<Bidexecinsttype> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(SINGLE_WINNING_ENTITY);
            case 2 -> Optional.of(MULTIPLE_WINNING_ENTITIES_AT_A_SINGLE_PRICE);
            case 3 -> Optional.of(MULTIPLE_WINNING_ENTITIES_AT_MULTIPLE_PRICES);
            default -> Optional.empty();
        };
    }
}
