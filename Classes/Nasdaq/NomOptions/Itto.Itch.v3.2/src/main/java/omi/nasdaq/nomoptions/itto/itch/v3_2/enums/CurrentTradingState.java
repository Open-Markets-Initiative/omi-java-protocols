package omi.nasdaq.nomoptions.itto.itch.v3_2.enums;

import java.util.Optional;

/**
 * Reflects the current trading state for the options security in the Nasdaq Options Market. The allowable values are:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CurrentTradingState {

    /**
     * Halt in effect
     */
    HALT_IN_EFFECT('H', "Halt in effect"),

    /**
     * Trading on Nasdaq
     */
    TRADING_ON_NASDAQ('T', "Trading on Nasdaq"),

    /**
     * Buy Side Trading Suspended, that is buy orders are not executable
     */
    BUY_SIDE_TRADING_SUSPENDED('B', "Buy Side Trading Suspended, that is buy orders are not executable"),

    /**
     * Sell Side Trading Suspended, that is sell orders are not executable
     */
    SELL_SIDE_TRADING_SUSPENDED('S', "Sell Side Trading Suspended, that is sell orders are not executable");

    private final char wire;

    private final String description;

    CurrentTradingState(char wire, String description) {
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
    public static Optional<CurrentTradingState> fromWire(char wire) {
        return switch (wire) {
            case 'H' -> Optional.of(HALT_IN_EFFECT);
            case 'T' -> Optional.of(TRADING_ON_NASDAQ);
            case 'B' -> Optional.of(BUY_SIDE_TRADING_SUSPENDED);
            case 'S' -> Optional.of(SELL_SIDE_TRADING_SUSPENDED);
            default -> Optional.empty();
        };
    }
}
