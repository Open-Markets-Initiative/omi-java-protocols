package omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.enums;

import java.util.Optional;

/**
 * (EDGX Only), space filled on other Cboe Equities Exchanges.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustomerIndicator {

    /**
     * Retail
     */
    RETAIL('R', "Retail");

    private final char wire;

    private final String description;

    CustomerIndicator(char wire, String description) {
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
    public static Optional<CustomerIndicator> fromWire(char wire) {
        return wire == 'R' ? Optional.of(RETAIL) : Optional.empty();
    }
}
