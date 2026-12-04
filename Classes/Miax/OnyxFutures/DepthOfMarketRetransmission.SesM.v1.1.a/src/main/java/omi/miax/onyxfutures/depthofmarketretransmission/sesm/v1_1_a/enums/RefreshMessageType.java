package omi.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_a.enums;

import java.util.Optional;

/**
 * Category of data being refreshed
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RefreshMessageType {

    /**
     * Refresh of all simple and complex instrument definitions
     */
    SIMPLE_COMPLEX_INSTRUMENT_DEFINITION_REFRESH('I', "Refresh of all simple and complex instrument definitions"),

    /**
     * Refresh of the trading status of every instrument
     */
    INSTRUMENT_TRADING_STATUS_REFRESH('T', "Refresh of the trading status of every instrument"),

    /**
     * Refresh of the current system state
     */
    SYSTEM_STATE_REFRESH('S', "Refresh of the current system state"),

    /**
     * Ordered replay of every message needed to rebuild the book
     */
    ORDER_BOOK_REFRESH('O', "Ordered replay of every message needed to rebuild the book");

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
            case 'I' -> Optional.of(SIMPLE_COMPLEX_INSTRUMENT_DEFINITION_REFRESH);
            case 'T' -> Optional.of(INSTRUMENT_TRADING_STATUS_REFRESH);
            case 'S' -> Optional.of(SYSTEM_STATE_REFRESH);
            case 'O' -> Optional.of(ORDER_BOOK_REFRESH);
            default -> Optional.empty();
        };
    }
}
