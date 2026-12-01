package omi.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums;

import java.util.Optional;

/**
 * The side of quote being requested. Values: “B” = buy quote requested. “S” = sell quote requested. “C” = request for cross “ ” (Space) = Double-sided quote requested
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Side {

    /**
     * Buy Quote Requested
     */
    BUY_QUOTE_REQUESTED('B', "Buy Quote Requested"),

    /**
     * Sell Quote Requested
     */
    SELL_QUOTE_REQUESTED('S', "Sell Quote Requested"),

    /**
     * Request For Cross
     */
    REQUEST_FOR_CROSS('C', "Request For Cross"),

    /**
     * Double Sided Quote Requested
     */
    DOUBLE_SIDED_QUOTE_REQUESTED(' ', "Double Sided Quote Requested");

    private final char wire;

    private final String description;

    Side(char wire, String description) {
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
    public static Optional<Side> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BUY_QUOTE_REQUESTED);
            case 'S' -> Optional.of(SELL_QUOTE_REQUESTED);
            case 'C' -> Optional.of(REQUEST_FOR_CROSS);
            case ' ' -> Optional.of(DOUBLE_SIDED_QUOTE_REQUESTED);
            default -> Optional.empty();
        };
    }
}
