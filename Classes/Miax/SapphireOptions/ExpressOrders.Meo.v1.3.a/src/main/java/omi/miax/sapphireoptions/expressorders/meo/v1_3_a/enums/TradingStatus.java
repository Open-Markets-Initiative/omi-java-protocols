package omi.miax.sapphireoptions.expressorders.meo.v1_3_a.enums;

import java.util.Optional;

/**
 * Trading status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Sapphire Has Halted Trading For This Underlying Symbol
     */
    SAPPHIRE_HAS_HALTED_TRADING_FOR_THIS_UNDERLYING_SYMBOL('H', "Sapphire Has Halted Trading For This Underlying Symbol"),

    /**
     * Sapphire Will Resume Trading Reopen For This Underlying Symbol
     */
    SAPPHIRE_WILL_RESUME_TRADING_REOPEN_FOR_THIS_UNDERLYING_SYMBOL('R', "Sapphire Will Resume Trading Reopen For This Underlying Symbol"),

    /**
     * Sapphire Will Open Trading For This Underlying Symbol
     */
    SAPPHIRE_WILL_OPEN_TRADING_FOR_THIS_UNDERLYING_SYMBOL('O', "Sapphire Will Open Trading For This Underlying Symbol"),

    /**
     * Sapphire Has Closed Trading For This Underlying Symbol
     */
    SAPPHIRE_HAS_CLOSED_TRADING_FOR_THIS_UNDERLYING_SYMBOL('C', "Sapphire Has Closed Trading For This Underlying Symbol");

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
            case 'H' -> Optional.of(SAPPHIRE_HAS_HALTED_TRADING_FOR_THIS_UNDERLYING_SYMBOL);
            case 'R' -> Optional.of(SAPPHIRE_WILL_RESUME_TRADING_REOPEN_FOR_THIS_UNDERLYING_SYMBOL);
            case 'O' -> Optional.of(SAPPHIRE_WILL_OPEN_TRADING_FOR_THIS_UNDERLYING_SYMBOL);
            case 'C' -> Optional.of(SAPPHIRE_HAS_CLOSED_TRADING_FOR_THIS_UNDERLYING_SYMBOL);
            default -> Optional.empty();
        };
    }
}
