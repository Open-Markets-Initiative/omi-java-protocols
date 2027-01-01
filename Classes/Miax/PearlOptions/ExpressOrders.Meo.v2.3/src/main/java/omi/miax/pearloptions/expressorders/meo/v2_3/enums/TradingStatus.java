package omi.miax.pearloptions.expressorders.meo.v2_3.enums;

import java.util.Optional;

/**
 * Trading status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Pearl Has Halted Trading For This Underlying Symbol
     */
    PEARL_HAS_HALTED_TRADING_FOR_THIS_UNDERLYING_SYMBOL('H', "Pearl Has Halted Trading For This Underlying Symbol"),

    /**
     * Pearl Will Resume Trading Reopen For This Underlying Symbol
     */
    PEARL_WILL_RESUME_TRADING_REOPEN_FOR_THIS_UNDERLYING_SYMBOL('R', "Pearl Will Resume Trading Reopen For This Underlying Symbol"),

    /**
     * Pearl Will Open Trading For This Underlying Symbol
     */
    PEARL_WILL_OPEN_TRADING_FOR_THIS_UNDERLYING_SYMBOL('O', "Pearl Will Open Trading For This Underlying Symbol"),

    /**
     * Pearl Has Closed Trading For This Underlying Symbol
     */
    PEARL_HAS_CLOSED_TRADING_FOR_THIS_UNDERLYING_SYMBOL('C', "Pearl Has Closed Trading For This Underlying Symbol");

    private final char wire;

    private final String description;

    TradingStatus(char wire, String description) {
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
    public static Optional<TradingStatus> fromWire(char wire) {
        return switch (wire) {
            case 'H' -> Optional.of(PEARL_HAS_HALTED_TRADING_FOR_THIS_UNDERLYING_SYMBOL);
            case 'R' -> Optional.of(PEARL_WILL_RESUME_TRADING_REOPEN_FOR_THIS_UNDERLYING_SYMBOL);
            case 'O' -> Optional.of(PEARL_WILL_OPEN_TRADING_FOR_THIS_UNDERLYING_SYMBOL);
            case 'C' -> Optional.of(PEARL_HAS_CLOSED_TRADING_FOR_THIS_UNDERLYING_SYMBOL);
            default -> Optional.empty();
        };
    }
}
