package omi.euronext.optiq.marketdatagateway.sbe.v5_28.enums;

import java.util.Optional;

/**
 * guaranteeIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum GuaranteeIndicator {

    /**
     * This_instrument_is_not_guaranteed
     */
    THISINSTRUMENTISNOTGUARANTEED((short) 0, "This_instrument_is_not_guaranteed"),

    /**
     * This_instrument_is_guaranteed
     */
    THISINSTRUMENTISGUARANTEED((short) 1, "This_instrument_is_guaranteed"),

    /**
     * This_instrument_is_not_clearable
     */
    THISINSTRUMENTISNOTCLEARABLE((short) 2, "This_instrument_is_not_clearable"),

    /**
     * Guaranteed_Cleared_Borrowing_Lending_Service
     */
    GUARANTEED_CLEARED_BORROWING_LENDING_SERVICE((short) 8, "Guaranteed_Cleared_Borrowing_Lending_Service"),

    /**
     * guaranteeIndicator
     */
    NO_VALUE((short) 255, "guaranteeIndicator");

    private final short wire;

    private final String description;

    GuaranteeIndicator(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<GuaranteeIndicator> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(THISINSTRUMENTISNOTGUARANTEED);
            case 1 -> Optional.of(THISINSTRUMENTISGUARANTEED);
            case 2 -> Optional.of(THISINSTRUMENTISNOTCLEARABLE);
            case 8 -> Optional.of(GUARANTEED_CLEARED_BORROWING_LENDING_SERVICE);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
