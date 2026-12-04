package omi.bmv.bmvmarketdata.product21.intra.v1_1.enums;

import java.util.Optional;

/**
 * "R" if benchmark was rebalanced in this calculation date, "N" otherwise
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Rebalance {

    /**
     * Rebalanced
     */
    REBALANCED('R', "Rebalanced"),

    /**
     * Not Rebalanced
     */
    NOT_REBALANCED('N', "Not Rebalanced");

    private final char wire;

    private final String description;

    Rebalance(char wire, String description) {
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
    public static Optional<Rebalance> fromWire(char wire) {
        return switch (wire) {
            case 'R' -> Optional.of(REBALANCED);
            case 'N' -> Optional.of(NOT_REBALANCED);
            default -> Optional.empty();
        };
    }
}
