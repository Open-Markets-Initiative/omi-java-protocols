package omi.cboe.cxeequities.binaryorderentry.boe3.v1_3.enums;

import java.util.Optional;

/**
 * Sweep chain specifying the routing strategy; each nibble is a venue in sweep priority order, the lowest being the final resting book
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RoutingInst {

    /**
     * A port-configured default is used (defaulting to Lit only)
     */
    PORT_DEFAULT(0, "A port-configured default is used (defaulting to Lit only)"),

    /**
     * Lit only (default)
     */
    LIT_ONLY(1, "Lit only (default)"),

    /**
     * Dark only
     */
    DARK_ONLY(2, "Dark only"),

    /**
     * Periodic Auction Book only
     */
    PERIODIC_AUCTION_BOOK_ONLY(3, "Periodic Auction Book only"),

    /**
     * Closing Cross only
     */
    CLOSING_CROSS_ONLY(4, "Closing Cross only"),

    /**
     * Dark then Lit
     */
    DARK_THEN_LIT(33, "Dark then Lit"),

    /**
     * Dark then PAB
     */
    DARK_THEN_PAB(35, "Dark then PAB"),

    /**
     * PAB or Lit
     */
    PAB_OR_LIT(49, "PAB or Lit"),

    /**
     * Dark then PAB or Lit
     */
    DARK_THEN_PAB_OR_LIT(561, "Dark then PAB or Lit"),

    /**
     * Dark Sweep (sequential interbook)
     */
    DARK_SWEEP(82, "Dark Sweep (sequential interbook)"),

    /**
     * Lit Sweep (sequential interbook)
     */
    LIT_SWEEP(81, "Lit Sweep (sequential interbook)");

    private final int wire;

    private final String description;

    RoutingInst(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<RoutingInst> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(PORT_DEFAULT);
            case 1 -> Optional.of(LIT_ONLY);
            case 2 -> Optional.of(DARK_ONLY);
            case 3 -> Optional.of(PERIODIC_AUCTION_BOOK_ONLY);
            case 4 -> Optional.of(CLOSING_CROSS_ONLY);
            case 33 -> Optional.of(DARK_THEN_LIT);
            case 35 -> Optional.of(DARK_THEN_PAB);
            case 49 -> Optional.of(PAB_OR_LIT);
            case 561 -> Optional.of(DARK_THEN_PAB_OR_LIT);
            case 82 -> Optional.of(DARK_SWEEP);
            case 81 -> Optional.of(LIT_SWEEP);
            default -> Optional.empty();
        };
    }
}
