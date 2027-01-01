package omi.cboe.edgxequities.binaryorderentry.boe3.v1_0_14.enums;

import java.util.Optional;

/**
 * 2nd character, for use with RoutStrategy = DIRC, TRIM, SLIM, SLIM+ only
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoutingModifier {

    /**
     * Eligible to route to DRT
     */
    ELIGIBLE_TO_ROUTE_TO_DRT('D', "Eligible to route to DRT"),

    /**
     * Route to displayed markets only
     */
    ROUTE_TO_DISPLAYED_MARKETS_ONLY('L', "Route to displayed markets only");

    private final char wire;

    private final String description;

    RoutingModifier(char wire, String description) {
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
    public static Optional<RoutingModifier> fromWire(char wire) {
        return switch (wire) {
            case 'D' -> Optional.of(ELIGIBLE_TO_ROUTE_TO_DRT);
            case 'L' -> Optional.of(ROUTE_TO_DISPLAYED_MARKETS_ONLY);
            default -> Optional.empty();
        };
    }
}
