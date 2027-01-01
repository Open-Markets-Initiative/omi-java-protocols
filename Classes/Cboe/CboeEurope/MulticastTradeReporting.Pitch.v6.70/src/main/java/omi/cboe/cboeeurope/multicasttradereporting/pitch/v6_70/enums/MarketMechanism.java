package omi.cboe.cboeeurope.multicasttradereporting.pitch.v6_70.enums;

import java.util.Optional;

/**
 * MMT Level level 1
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketMechanism {

    /**
     * Central Limit Order Book
     */
    CENTRAL_LIMIT_ORDER_BOOK('1', "Central Limit Order Book"),

    /**
     * Quote Driven Market
     */
    QUOTE_DRIVEN_MARKET('2', "Quote Driven Market"),

    /**
     * Dark Order Book
     */
    DARK_ORDER_BOOK('3', "Dark Order Book"),

    /**
     * Off Book
     */
    OFF_BOOK('4', "Off Book"),

    /**
     * Periodic Auction
     */
    PERIODIC_AUCTION('5', "Periodic Auction"),

    /**
     * Request For Quotes
     */
    REQUEST_FOR_QUOTES('6', "Request For Quotes"),

    /**
     * Any Other Including Hybrid Original Esma Definition
     */
    ANY_OTHER_INCLUDING_HYBRID_ORIGINAL_ESMA_DEFINITION('7', "Any Other Including Hybrid Original Esma Definition"),

    /**
     * Hybrid System Revised Esma Definition
     */
    HYBRID_SYSTEM_REVISED_ESMA_DEFINITION('8', "Hybrid System Revised Esma Definition"),

    /**
     * Any Other Excluding Hybrid Revised Esma Definition
     */
    ANY_OTHER_EXCLUDING_HYBRID_REVISED_ESMA_DEFINITION('9', "Any Other Excluding Hybrid Revised Esma Definition");

    private final char wire;

    private final String description;

    MarketMechanism(char wire, String description) {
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
    public static Optional<MarketMechanism> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(CENTRAL_LIMIT_ORDER_BOOK);
            case '2' -> Optional.of(QUOTE_DRIVEN_MARKET);
            case '3' -> Optional.of(DARK_ORDER_BOOK);
            case '4' -> Optional.of(OFF_BOOK);
            case '5' -> Optional.of(PERIODIC_AUCTION);
            case '6' -> Optional.of(REQUEST_FOR_QUOTES);
            case '7' -> Optional.of(ANY_OTHER_INCLUDING_HYBRID_ORIGINAL_ESMA_DEFINITION);
            case '8' -> Optional.of(HYBRID_SYSTEM_REVISED_ESMA_DEFINITION);
            case '9' -> Optional.of(ANY_OTHER_EXCLUDING_HYBRID_REVISED_ESMA_DEFINITION);
            default -> Optional.empty();
        };
    }
}
