package omi.nasdaq.phlxoptions.quoting.sqf.v9_0.enums;

import java.util.Optional;

/**
 * H=Halt in effect, T=Trading Resumed
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingState {

    /**
     * Halt in Effect
     */
    HALT_IN_EFFECT('H', "Halt in Effect"),

    /**
     * Trading Resumed
     */
    TRADING_RESUMED('T', "Trading Resumed");

    private final char wire;

    private final String description;

    TradingState(char wire, String description) {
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
    public static Optional<TradingState> fromWire(char wire) {
        return switch (wire) {
            case 'H' -> Optional.of(HALT_IN_EFFECT);
            case 'T' -> Optional.of(TRADING_RESUMED);
            default -> Optional.empty();
        };
    }
}
