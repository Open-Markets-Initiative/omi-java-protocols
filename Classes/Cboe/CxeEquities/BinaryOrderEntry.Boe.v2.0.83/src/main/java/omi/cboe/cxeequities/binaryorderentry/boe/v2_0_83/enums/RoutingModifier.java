package omi.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums;

import java.util.Optional;

/**
 * 2nd character: the book or sweep
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoutingModifier {

    /**
     * BD = Cboe Dark Book Only (hidden midpoint peg orders only)
     */
    CBOE_DARK_BOOK_ONLY('D', "BD = Cboe Dark Book Only (hidden midpoint peg orders only)"),

    /**
     * BA = Cboe Automatic Dark Routed (routes to Cboe Integrated Book if order is Large In Scale (LIS) or is not a midpoint order, otherwise routes midpoint non-LIS orders to Cboe Dark Book)
     */
    CBOE_AUTOMATIC_DARK_ROUTED('A', "BA = Cboe Automatic Dark Routed (routes to Cboe Integrated Book if order is Large In Scale (LIS) or is not a midpoint order, otherwise routes midpoint non-LIS orders to Cboe Dark Book)"),

    /**
     * BP = Cboe Periodic Auction book
     */
    CBOE_PERIODIC_AUCTION_BOOK('P', "BP = Cboe Periodic Auction book"),

    /**
     * BH = Dark Periodic Sweep (midpoint peg orders)
     */
    DARK_PERIODIC_SWEEP('H', "BH = Dark Periodic Sweep (midpoint peg orders)"),

    /**
     * BU = Cboe Closing Cross
     */
    CBOE_CLOSING_CROSS('U', "BU = Cboe Closing Cross"),

    /**
     * BL = Periodic Lit Sweep
     */
    PERIODIC_LIT_SWEEP('L', "BL = Periodic Lit Sweep"),

    /**
     * BM = Dark Periodic Lit Sweep
     */
    DARK_PERIODIC_LIT_SWEEP('M', "BM = Dark Periodic Lit Sweep");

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
            case 'D' -> Optional.of(CBOE_DARK_BOOK_ONLY);
            case 'A' -> Optional.of(CBOE_AUTOMATIC_DARK_ROUTED);
            case 'P' -> Optional.of(CBOE_PERIODIC_AUCTION_BOOK);
            case 'H' -> Optional.of(DARK_PERIODIC_SWEEP);
            case 'U' -> Optional.of(CBOE_CLOSING_CROSS);
            case 'L' -> Optional.of(PERIODIC_LIT_SWEEP);
            case 'M' -> Optional.of(DARK_PERIODIC_LIT_SWEEP);
            default -> Optional.empty();
        };
    }
}
