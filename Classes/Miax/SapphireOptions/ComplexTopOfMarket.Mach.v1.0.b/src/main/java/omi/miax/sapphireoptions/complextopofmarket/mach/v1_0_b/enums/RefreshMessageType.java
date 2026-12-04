package omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.enums;

import java.util.Optional;

/**
 * Identifies the data set the firm is requesting a refresh of.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RefreshMessageType {

    /**
     * Simple Series Update Refresh
     */
    SIMPLE_SERIES_UPDATE_REFRESH('P', "Simple Series Update Refresh"),

    /**
     * Complex Strategy Update Refresh
     */
    COMPLEX_STRATEGY_UPDATE_REFRESH('C', "Complex Strategy Update Refresh"),

    /**
     * Top Of Strategy Market Refresh
     */
    TOP_OF_STRATEGY_MARKET_REFRESH('T', "Top Of Strategy Market Refresh"),

    /**
     * Underlying Trading Status Refresh
     */
    UNDERLYING_TRADING_STATUS_REFRESH('U', "Underlying Trading Status Refresh"),

    /**
     * System State Refresh
     */
    SYSTEM_STATE_REFRESH('S', "System State Refresh");

    private final char wire;

    private final String description;

    RefreshMessageType(char wire, String description) {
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
    public static Optional<RefreshMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(SIMPLE_SERIES_UPDATE_REFRESH);
            case 'C' -> Optional.of(COMPLEX_STRATEGY_UPDATE_REFRESH);
            case 'T' -> Optional.of(TOP_OF_STRATEGY_MARKET_REFRESH);
            case 'U' -> Optional.of(UNDERLYING_TRADING_STATUS_REFRESH);
            case 'S' -> Optional.of(SYSTEM_STATE_REFRESH);
            default -> Optional.empty();
        };
    }
}
