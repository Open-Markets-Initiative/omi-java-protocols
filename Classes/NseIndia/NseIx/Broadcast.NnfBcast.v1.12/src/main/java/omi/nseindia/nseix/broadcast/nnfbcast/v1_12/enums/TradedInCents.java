package omi.nseindia.nseix.broadcast.nnfbcast.v1_12.enums;

import java.util.Optional;

/**
 * C when the contract is traded in cents
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradedInCents {

    /**
     * Traded In Cents
     */
    TRADED_IN_CENTS('C', "Traded In Cents");

    private final char wire;

    private final String description;

    TradedInCents(char wire, String description) {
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
    public static Optional<TradedInCents> fromWire(char wire) {
        return wire == 'C' ? Optional.of(TRADED_IN_CENTS) : Optional.empty();
    }
}
