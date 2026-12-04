package omi.miax.sapphireoptions.liquidityfeed.mach.v1_0_a.enums;

import java.util.Optional;

/**
 * Identifies the data set the firm is requesting a refresh of.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RefreshMessageType {

    /**
     * Series Update Refresh
     */
    SERIES_UPDATE_REFRESH('P', "Series Update Refresh"),

    /**
     * Underlying Trading Status Refresh
     */
    UNDERLYING_TRADING_STATUS_REFRESH('U', "Underlying Trading Status Refresh"),

    /**
     * System State Refresh
     */
    SYSTEM_STATE_REFRESH('S', "System State Refresh"),

    /**
     * Order Book Refresh
     */
    ORDER_BOOK_REFRESH('O', "Order Book Refresh"),

    /**
     * Complex Strategy Definition Refresh
     */
    COMPLEX_STRATEGY_DEFINITION_REFRESH('C', "Complex Strategy Definition Refresh");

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
            case 'P' -> Optional.of(SERIES_UPDATE_REFRESH);
            case 'U' -> Optional.of(UNDERLYING_TRADING_STATUS_REFRESH);
            case 'S' -> Optional.of(SYSTEM_STATE_REFRESH);
            case 'O' -> Optional.of(ORDER_BOOK_REFRESH);
            case 'C' -> Optional.of(COMPLEX_STRATEGY_DEFINITION_REFRESH);
            default -> Optional.empty();
        };
    }
}
