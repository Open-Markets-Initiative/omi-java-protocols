package omi.cboe.bxeequities.binaryorderentry.boe.v2_0_41.enums;

import java.util.Optional;

/**
 * 1st character: the target destination
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoutingDestination {

    /**
     * Cboe Only (default)
     */
    CBOE_ONLY('B', "Cboe Only (default)"),

    /**
     * Cboe Only - Post Only (will reject rather than remove visible liquidity)
     */
    CBOE_ONLY_POST_ONLY('P', "Cboe Only - Post Only (will reject rather than remove visible liquidity)"),

    /**
     * Dark Sweep (interbook)
     */
    DARK_SWEEP('U', "Dark Sweep (interbook)"),

    /**
     * Dark Lit (best price)
     */
    DARK_LIT('u', "Dark Lit (best price)"),

    /**
     * Lit Sweep (interbook, best price)
     */
    LIT_SWEEP_BEST_PRICE('W', "Lit Sweep (interbook, best price)"),

    /**
     * Lit Sweep (interbook, sequential)
     */
    LIT_SWEEP_SEQUENTIAL('X', "Lit Sweep (interbook, sequential)"),

    /**
     * Smart Route to visible markets
     */
    SMART_ROUTE_TO_VISIBLE_MARKETS('R', "Smart Route to visible markets"),

    /**
     * Cboe+ DRTOnly
     */
    CBOE_PLUS_DRT_ONLY('L', "Cboe+ DRTOnly"),

    /**
     * Cboe+ Primary Listing Exchange
     */
    CBOE_PLUS_PRIMARY_LISTING_EXCHANGE('Y', "Cboe+ Primary Listing Exchange");

    private final char wire;

    private final String description;

    RoutingDestination(char wire, String description) {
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
    public static Optional<RoutingDestination> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(CBOE_ONLY);
            case 'P' -> Optional.of(CBOE_ONLY_POST_ONLY);
            case 'U' -> Optional.of(DARK_SWEEP);
            case 'u' -> Optional.of(DARK_LIT);
            case 'W' -> Optional.of(LIT_SWEEP_BEST_PRICE);
            case 'X' -> Optional.of(LIT_SWEEP_SEQUENTIAL);
            case 'R' -> Optional.of(SMART_ROUTE_TO_VISIBLE_MARKETS);
            case 'L' -> Optional.of(CBOE_PLUS_DRT_ONLY);
            case 'Y' -> Optional.of(CBOE_PLUS_PRIMARY_LISTING_EXCHANGE);
            default -> Optional.empty();
        };
    }
}
