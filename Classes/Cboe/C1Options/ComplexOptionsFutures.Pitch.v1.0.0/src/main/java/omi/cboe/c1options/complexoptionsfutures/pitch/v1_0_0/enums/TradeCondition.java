package omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.enums;

import java.util.Optional;

/**
 * N = Future Options auto electronic trade - Electronic execution of a multi leg future/options order traded on the complex book M = Future Options auction trade - Electronic execution of a multi leg future/options order traded in a two sided auction P = Future Options cross - Electronic execution of a multi leg future/options order traded in a two sided crossing mechanism that does not go through an exposure period
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCondition {

    /**
     * Electronic execution of a multi leg future/options order traded on the complex book
     */
    FUTURE_OPTIONS_AUTO_ELECTRONIC_TRADE('N', "Electronic execution of a multi leg future/options order traded on the complex book"),

    /**
     * Electronic execution of a multi leg future/options order traded in a two sided auction
     */
    FUTURE_OPTIONS_AUCTION_TRADE('M', "Electronic execution of a multi leg future/options order traded in a two sided auction"),

    /**
     * Electronic execution of a multi leg future/options order traded in a two sided crossing mechanism that does not go through an exposure period
     */
    FUTURE_OPTIONS_CROSS('P', "Electronic execution of a multi leg future/options order traded in a two sided crossing mechanism that does not go through an exposure period");

    private final char wire;

    private final String description;

    TradeCondition(char wire, String description) {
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
    public static Optional<TradeCondition> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(FUTURE_OPTIONS_AUTO_ELECTRONIC_TRADE);
            case 'M' -> Optional.of(FUTURE_OPTIONS_AUCTION_TRADE);
            case 'P' -> Optional.of(FUTURE_OPTIONS_CROSS);
            default -> Optional.empty();
        };
    }
}
