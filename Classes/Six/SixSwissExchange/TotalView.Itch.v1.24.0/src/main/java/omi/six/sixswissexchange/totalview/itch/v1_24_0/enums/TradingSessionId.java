package omi.six.sixswissexchange.totalview.itch.v1_24_0.enums;

import java.util.Optional;

/**
 * Trading Session Id
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingSessionId {

    /**
     * Opening Auction
     */
    OPENING_AUCTION('0', "Opening Auction"),

    /**
     * Intraday Auction
     */
    INTRADAY_AUCTION('1', "Intraday Auction"),

    /**
     * Continuous Trading
     */
    CONTINUOUS_TRADING('2', "Continuous Trading"),

    /**
     * Closing Auction
     */
    CLOSING_AUCTION('3', "Closing Auction"),

    /**
     * At Market Close (Trading-At-Last)
     */
    AT_MARKET_CLOSE('4', "At Market Close (Trading-At-Last)");

    private final char wire;

    private final String description;

    TradingSessionId(char wire, String description) {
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
    public static Optional<TradingSessionId> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(OPENING_AUCTION);
            case '1' -> Optional.of(INTRADAY_AUCTION);
            case '2' -> Optional.of(CONTINUOUS_TRADING);
            case '3' -> Optional.of(CLOSING_AUCTION);
            case '4' -> Optional.of(AT_MARKET_CLOSE);
            default -> Optional.empty();
        };
    }
}
