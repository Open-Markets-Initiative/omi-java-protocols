package omi.bmv.bmvmarketdata.product29.intra.v1_1.enums;

import java.util.Optional;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Message sent by instrument when the best bid is modified in the electronic book by the Origin Exchange; denotes the side that is modified, the sale or the purchase.
     */
    LAST_QUOTE_MESSAGE((short) 109, "Message sent by instrument when the best bid is modified in the electronic book by the Origin Exchange; denotes the side that is modified, the sale or the purchase."),

    /**
     * Trading statistics by trade.
     */
    BENCHMARK_TRADE_MESSAGE((short) 58, "Trading statistics by trade."),

    /**
     * Measures time proportion that a stock Exchange maintains the best bid and (or) ask throughout the session.
     */
    PRICE_LEADERBOARD_MESSAGE((short) 64, "Measures time proportion that a stock Exchange maintains the best bid and (or) ask throughout the session."),

    /**
     * Quotes composition analysis, full and first ten depth levels
     */
    TRADING_SNIPER_MESSAGE((short) 60, "Quotes composition analysis, full and first ten depth levels"),

    /**
     * Identify the deepest quotes depth for the national best bid and offer.
     */
    DEPTH_AT_BEST_PRICES_MESSAGE((short) 94, "Identify the deepest quotes depth for the national best bid and offer.");

    private final short wire;

    private final String description;

    MessageType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<MessageType> fromWire(short wire) {
        return switch (wire) {
            case 109 -> Optional.of(LAST_QUOTE_MESSAGE);
            case 58 -> Optional.of(BENCHMARK_TRADE_MESSAGE);
            case 64 -> Optional.of(PRICE_LEADERBOARD_MESSAGE);
            case 60 -> Optional.of(TRADING_SNIPER_MESSAGE);
            case 94 -> Optional.of(DEPTH_AT_BEST_PRICES_MESSAGE);
            default -> Optional.empty();
        };
    }
}
