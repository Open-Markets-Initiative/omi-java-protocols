package omi.box.boxoptions.solaorderentry.sail.v2_25.enums;

import java.util.Optional;

/**
 * Type of cancellation A: All L: Locked O: OrdersOnly Q: QuotesOnly
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DisconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly {

    /**
     * All
     */
    ALL('A', "All"),

    /**
     * Locked
     */
    LOCKED('L', "Locked"),

    /**
     * Orders Only
     */
    ORDERS_ONLY('O', "Orders Only"),

    /**
     * Quotes Only
     */
    QUOTES_ONLY('Q', "Quotes Only");

    private final char wire;

    private final String description;

    DisconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly(char wire, String description) {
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
    public static Optional<DisconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ALL);
            case 'L' -> Optional.of(LOCKED);
            case 'O' -> Optional.of(ORDERS_ONLY);
            case 'Q' -> Optional.of(QUOTES_ONLY);
            default -> Optional.empty();
        };
    }
}
