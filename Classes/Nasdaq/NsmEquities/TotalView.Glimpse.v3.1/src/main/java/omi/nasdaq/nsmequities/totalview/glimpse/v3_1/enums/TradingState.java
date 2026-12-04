package omi.nasdaq.nsmequities.totalview.glimpse.v3_1.enums;

import java.util.Optional;

/**
 * Indicates the current trading state for the stock.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingState {

    /**
     * Halted or paused on NASDAQ and all UTP participants
     */
    HALTED_ACROSS_UTP('H', "Halted or paused on NASDAQ and all UTP participants"),

    /**
     * Halted or paused on NASDAQ OMX
     */
    HALTED_ON_NASDAQ_OMX('V', "Halted or paused on NASDAQ OMX"),

    /**
     * Quotation only period for cross-SRO halt or pause
     */
    QUOTATION_ONLY_PERIOD_ACROSS_SRO('Q', "Quotation only period for cross-SRO halt or pause"),

    /**
     * Quotation only period for NASDAQ OMX only halt or pause
     */
    QUOTATION_ONLY_PERIOD_ON_NASDAQ_OMX('R', "Quotation only period for NASDAQ OMX only halt or pause"),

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
            case 'H' -> Optional.of(HALTED_ACROSS_UTP);
            case 'V' -> Optional.of(HALTED_ON_NASDAQ_OMX);
            case 'Q' -> Optional.of(QUOTATION_ONLY_PERIOD_ACROSS_SRO);
            case 'R' -> Optional.of(QUOTATION_ONLY_PERIOD_ON_NASDAQ_OMX);
            case 'T' -> Optional.of(TRADING);
            default -> Optional.empty();
        };
    }
}
