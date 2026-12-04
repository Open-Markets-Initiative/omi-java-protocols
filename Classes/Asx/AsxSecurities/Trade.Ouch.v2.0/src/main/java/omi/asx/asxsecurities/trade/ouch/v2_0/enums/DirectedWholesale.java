package omi.asx.asxsecurities.trade.ouch.v2_0.enums;

import java.util.Optional;

/**
 * Directed wholesale indicator for agency orders and transactions.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DirectedWholesale {

    /**
     * True
     */
    TRUE('Y', "True"),

    /**
     * False (default)
     */
    FALSE_DEFAULT('N', "False (default)");

    private final char wire;

    private final String description;

    DirectedWholesale(char wire, String description) {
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
    public static Optional<DirectedWholesale> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(TRUE);
            case 'N' -> Optional.of(FALSE_DEFAULT);
            default -> Optional.empty();
        };
    }
}
