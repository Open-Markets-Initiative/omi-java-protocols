package omi.miax.pearloptions.expressorders.meo.v2_0_d.enums;

import java.util.Optional;

/**
 * Mass cancel scope
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassCancelScope {

    /**
     * Mass-Cancel all open Binary Orders and block all subsequent Binary Orders (including immediate orders)
     */
    MASS_CANCEL_ALL_OPEN_BINARY_ORDERS_AND_BLOCK_ALL_SUBSEQUENT_BINARY_ORDERS('A', "Mass-Cancel all open Binary Orders and block all subsequent Binary Orders (including immediate orders)"),

    /**
     * Mass-Cancel all open Binary Orders. All subsequent Binary Orders will be blocked except immediate orders
     */
    MASS_CANCEL_ALL_OPEN_BINARY_ORDERS('D', "Mass-Cancel all open Binary Orders. All subsequent Binary Orders will be blocked except immediate orders");

    private final char wire;

    private final String description;

    MassCancelScope(char wire, String description) {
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
    public static Optional<MassCancelScope> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(MASS_CANCEL_ALL_OPEN_BINARY_ORDERS_AND_BLOCK_ALL_SUBSEQUENT_BINARY_ORDERS);
            case 'D' -> Optional.of(MASS_CANCEL_ALL_OPEN_BINARY_ORDERS);
            default -> Optional.empty();
        };
    }
}
