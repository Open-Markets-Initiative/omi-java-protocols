package omi.nasdaq.nsmequities.totalview.glimpse.v4_0.enums;

import java.util.Optional;

/**
 * Indicates the current trading state for the stock.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingState {

    /**
     * Halted or paused across all U.S. equity markets / SROs
     */
    HALTED_ACROSS_SR_OS('H', "Halted or paused across all U.S. equity markets / SROs"),

    /**
     * Halted or paused on NASDAQ only
     */
    HALTED_ON_NASDAQ_ONLY('V', "Halted or paused on NASDAQ only"),

    /**
     * Quotation only period for cross-SRO halt or pause
     */
    QUOTATION_ONLY_PERIOD_ACROSS_SRO('Q', "Quotation only period for cross-SRO halt or pause"),

    /**
     * Quotation only period for NASDAQ only halt or pause
     */
    QUOTATION_ONLY_PERIOD_ON_NASDAQ_ONLY('R', "Quotation only period for NASDAQ only halt or pause"),

    /**
     * Trading on NASDAQ OMX
     */
    TRADING('T', "Trading on NASDAQ OMX");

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
            case 'H' -> Optional.of(HALTED_ACROSS_SR_OS);
            case 'V' -> Optional.of(HALTED_ON_NASDAQ_ONLY);
            case 'Q' -> Optional.of(QUOTATION_ONLY_PERIOD_ACROSS_SRO);
            case 'R' -> Optional.of(QUOTATION_ONLY_PERIOD_ON_NASDAQ_ONLY);
            case 'T' -> Optional.of(TRADING);
            default -> Optional.empty();
        };
    }
}
