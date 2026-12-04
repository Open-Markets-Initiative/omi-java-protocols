package omi.lseg.lse24.mifid2posttraderecovery.gtp.v1_0.enums;

import java.util.Optional;

/**
 * Market mechanism the trade was executed under.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketMechanism {

    /**
     * Central Limit Order Book
     */
    CENTRAL_LIMIT_ORDER_BOOK('1', "Central Limit Order Book"),

    /**
     * Request For Quote
     */
    REQUEST_FOR_QUOTE('6', "Request For Quote");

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
            case '6' -> Optional.of(REQUEST_FOR_QUOTE);
            default -> Optional.empty();
        };
    }
}
