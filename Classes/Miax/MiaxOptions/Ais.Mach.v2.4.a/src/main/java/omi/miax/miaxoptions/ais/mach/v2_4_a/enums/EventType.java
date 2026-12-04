package omi.miax.miaxoptions.ais.mach.v2_4_a.enums;

import java.util.Optional;

/**
 * Type of Event
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventType {

    /**
     * Liquidity Refresh Mechanism
     */
    LIQUIDITY_REFRESH_MECHANISM('L', "Liquidity Refresh Mechanism"),

    /**
     * Opening Reopening Imbalance Mechanism
     */
    OPENING_REOPENING_IMBALANCE_MECHANISM('O', "Opening Reopening Imbalance Mechanism"),

    /**
     * Route Mechanism
     */
    ROUTE_MECHANISM('R', "Route Mechanism"),

    /**
     * Miax Prime Paired Order
     */
    MIAX_PRIME_PAIRED_ORDER('P', "Miax Prime Paired Order"),

    /**
     * Settlement Opening Imbalance Mechanism
     */
    SETTLEMENT_OPENING_IMBALANCE_MECHANISM('S', "Settlement Opening Imbalance Mechanism"),

    /**
     * Liquidity Exposure Process
     */
    LIQUIDITY_EXPOSURE_PROCESS('E', "Liquidity Exposure Process"),

    /**
     * Complex Order Auction
     */
    COMPLEX_ORDER_AUCTION('C', "Complex Order Auction");

    private final char wire;

    private final String description;

    EventType(char wire, String description) {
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
    public static Optional<EventType> fromWire(char wire) {
        return switch (wire) {
            case 'L' -> Optional.of(LIQUIDITY_REFRESH_MECHANISM);
            case 'O' -> Optional.of(OPENING_REOPENING_IMBALANCE_MECHANISM);
            case 'R' -> Optional.of(ROUTE_MECHANISM);
            case 'P' -> Optional.of(MIAX_PRIME_PAIRED_ORDER);
            case 'S' -> Optional.of(SETTLEMENT_OPENING_IMBALANCE_MECHANISM);
            case 'E' -> Optional.of(LIQUIDITY_EXPOSURE_PROCESS);
            case 'C' -> Optional.of(COMPLEX_ORDER_AUCTION);
            default -> Optional.empty();
        };
    }
}
