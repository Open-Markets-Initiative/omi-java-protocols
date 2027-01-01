package omi.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums;

import java.util.Optional;

/**
 * 1st character: Firm Filter
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FirmFilter {

    /**
     * No filtering by firm is performed
     */
    NO_FILTERING_BY_FIRM('A', "No filtering by firm is performed"),

    /**
     * All orders that were sent under the firm specified in TradingFirm will be cancelled
     */
    SPECIFIED_TRADING_FIRM('F', "All orders that were sent under the firm specified in TradingFirm will be cancelled");

    private final char wire;

    private final String description;

    FirmFilter(char wire, String description) {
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
    public static Optional<FirmFilter> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(NO_FILTERING_BY_FIRM);
            case 'F' -> Optional.of(SPECIFIED_TRADING_FIRM);
            default -> Optional.empty();
        };
    }
}
