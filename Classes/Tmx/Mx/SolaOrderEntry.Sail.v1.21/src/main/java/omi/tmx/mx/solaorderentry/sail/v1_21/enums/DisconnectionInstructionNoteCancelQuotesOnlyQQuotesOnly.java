package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Type of cancellation: A = All Q = QuotesOnly O = OrdersOnly S = StopOrdersOnly M = MarketOrdersOnly
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DisconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly {

    /**
     * All
     */
    ALL('A', "All"),

    /**
     * Quotes Only
     */
    QUOTES_ONLY('Q', "Quotes Only"),

    /**
     * Orders Only
     */
    ORDERS_ONLY('O', "Orders Only"),

    /**
     * Stop Orders Only
     */
    STOP_ORDERS_ONLY('S', "Stop Orders Only"),

    /**
     * Market Orders Only
     */
    MARKET_ORDERS_ONLY('M', "Market Orders Only");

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
            case 'Q' -> Optional.of(QUOTES_ONLY);
            case 'O' -> Optional.of(ORDERS_ONLY);
            case 'S' -> Optional.of(STOP_ORDERS_ONLY);
            case 'M' -> Optional.of(MARKET_ORDERS_ONLY);
            default -> Optional.empty();
        };
    }
}
