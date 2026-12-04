package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

import java.util.Optional;

/**
 * Indicates if this bond is linked to a floating rate.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LinkedToFloatingRate {

    /**
     * None
     */
    NONE('N', "None"),

    /**
     * Cpi Index
     */
    CPI_INDEX('C', "Cpi Index");

    private final char wire;

    private final String description;

    LinkedToFloatingRate(char wire, String description) {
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
    public static Optional<LinkedToFloatingRate> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NONE);
            case 'C' -> Optional.of(CPI_INDEX);
            default -> Optional.empty();
        };
    }
}
