package omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.enums;

import java.util.Optional;

/**
 * The pre-trade transparency waiver the execution was made under
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum WaiverType {

    /**
     * No waiver
     */
    NO_WAIVER('-', "No waiver"),

    /**
     * Reference Price (Dark Book) (RFPT)
     */
    REFERENCE_PRICE('3', "Reference Price (Dark Book) (RFPT)"),

    /**
     * Large In Scale
     */
    LARGE_IN_SCALE('9', "Large In Scale"),

    /**
     * Order Management Facility (Iceberg)
     */
    ORDER_MANAGEMENT_FACILITY('A', "Order Management Facility (Iceberg)");

    private final char wire;

    private final String description;

    WaiverType(char wire, String description) {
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
    public static Optional<WaiverType> fromWire(char wire) {
        return switch (wire) {
            case '-' -> Optional.of(NO_WAIVER);
            case '3' -> Optional.of(REFERENCE_PRICE);
            case '9' -> Optional.of(LARGE_IN_SCALE);
            case 'A' -> Optional.of(ORDER_MANAGEMENT_FACILITY);
            default -> Optional.empty();
        };
    }
}
