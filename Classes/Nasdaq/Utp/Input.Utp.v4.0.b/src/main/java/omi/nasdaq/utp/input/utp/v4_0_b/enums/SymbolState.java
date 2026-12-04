package omi.nasdaq.utp.input.utp.v4_0_b.enums;

import java.util.Optional;

/**
 * Symbol Trading Status (H=Halt, Q=Quotation, T=Trading, P=Volatility Pause)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SymbolState {

    /**
     * Trading Halt
     */
    TRADING_HALT('H', "Trading Halt"),

    /**
     * Quotation Only
     */
    QUOTATION_ONLY('Q', "Quotation Only"),

    /**
     * Trading
     */
    TRADING('T', "Trading"),

    /**
     * Volatility Trading Pause
     */
    VOLATILITY_TRADING_PAUSE('P', "Volatility Trading Pause");

    private final char wire;

    private final String description;

    SymbolState(char wire, String description) {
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
    public static Optional<SymbolState> fromWire(char wire) {
        return switch (wire) {
            case 'H' -> Optional.of(TRADING_HALT);
            case 'Q' -> Optional.of(QUOTATION_ONLY);
            case 'T' -> Optional.of(TRADING);
            case 'P' -> Optional.of(VOLATILITY_TRADING_PAUSE);
            default -> Optional.empty();
        };
    }
}
