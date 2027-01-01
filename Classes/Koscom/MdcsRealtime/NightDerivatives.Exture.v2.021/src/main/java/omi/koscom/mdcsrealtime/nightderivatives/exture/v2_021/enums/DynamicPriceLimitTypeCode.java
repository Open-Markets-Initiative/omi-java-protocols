package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * Dynamic Price Limit Type Code 0: Removal 1: Applying 2: Reapplying.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DynamicPriceLimitTypeCode {

    /**
     * Removal
     */
    REMOVAL('0', "Removal"),

    /**
     * Applying
     */
    APPLYING('1', "Applying"),

    /**
     * Reapplying
     */
    REAPPLYING('2', "Reapplying");

    private final char wire;

    private final String description;

    DynamicPriceLimitTypeCode(char wire, String description) {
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
    public static Optional<DynamicPriceLimitTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(REMOVAL);
            case '1' -> Optional.of(APPLYING);
            case '2' -> Optional.of(REAPPLYING);
            default -> Optional.empty();
        };
    }
}
