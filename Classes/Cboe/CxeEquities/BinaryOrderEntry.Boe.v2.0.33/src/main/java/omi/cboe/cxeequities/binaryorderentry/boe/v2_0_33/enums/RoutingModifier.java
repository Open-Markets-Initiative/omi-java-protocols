package omi.cboe.cxeequities.binaryorderentry.boe.v2_0_33.enums;

import java.util.Optional;

/**
 * 2nd character: the book, or whether to re-route on lock/cross
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoutingModifier {

    /**
     * BD = Bats Dark Book Only (hidden midpoint peg orders only)
     */
    BATS_DARK_BOOK_ONLY('D', "BD = Bats Dark Book Only (hidden midpoint peg orders only)"),

    /**
     * BA = Bats Automatic Dark Routed (routes to Bats Integrated Book if order is Large In Scale (LIS) or is not a midpoint order, otherwise routes midpoint non-LIS orders to Bats Dark Book)
     */
    BATS_AUTOMATIC_DARK_ROUTED('A', "BA = Bats Automatic Dark Routed (routes to Bats Integrated Book if order is Large In Scale (LIS) or is not a midpoint order, otherwise routes midpoint non-LIS orders to Bats Dark Book)"),

    /**
     * BP = Bats Periodic Auction book; the deprecated PP is Y, Primary Listing Exchange
     */
    BATS_PERIODIC_AUCTION_BOOK('P', "BP = Bats Periodic Auction book; the deprecated PP is Y, Primary Listing Exchange"),

    /**
     * Do not Re-Route (default)
     */
    DO_NOT_RE_ROUTE('N', "Do not Re-Route (default)"),

    /**
     * Re-Route only if another market crosses the limit
     */
    RE_ROUTE_ONLY_IF_ANOTHER_MARKET_CROSSES_THE_LIMIT('C', "Re-Route only if another market crosses the limit"),

    /**
     * Re-Route only if another market locks or crosses the limit; the deprecated PL is L, DRTOnly
     */
    RE_ROUTE_ONLY_IF_ANOTHER_MARKET_LOCKS_OR_CROSSES_THE_LIMIT('L', "Re-Route only if another market locks or crosses the limit; the deprecated PL is L, DRTOnly");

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
            case 'D' -> Optional.of(BATS_DARK_BOOK_ONLY);
            case 'A' -> Optional.of(BATS_AUTOMATIC_DARK_ROUTED);
            case 'P' -> Optional.of(BATS_PERIODIC_AUCTION_BOOK);
            case 'N' -> Optional.of(DO_NOT_RE_ROUTE);
            case 'C' -> Optional.of(RE_ROUTE_ONLY_IF_ANOTHER_MARKET_CROSSES_THE_LIMIT);
            case 'L' -> Optional.of(RE_ROUTE_ONLY_IF_ANOTHER_MARKET_LOCKS_OR_CROSSES_THE_LIMIT);
            default -> Optional.empty();
        };
    }
}
