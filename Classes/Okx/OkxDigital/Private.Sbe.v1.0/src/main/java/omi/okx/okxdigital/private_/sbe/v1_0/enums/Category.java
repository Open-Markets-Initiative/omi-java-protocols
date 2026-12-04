package omi.okx.okxdigital.private_.sbe.v1_0.enums;

import java.util.Optional;

/**
 * category
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Category {

    /**
     * NORMAL
     */
    NORMAL((byte) 0, "NORMAL"),

    /**
     * TWAP
     */
    TWAP((byte) 1, "TWAP"),

    /**
     * ADL
     */
    ADL((byte) 2, "ADL"),

    /**
     * FULL_LIQUIDATION
     */
    FULL_LIQUIDATION((byte) 3, "FULL_LIQUIDATION"),

    /**
     * PARTIAL_LIQUIDATION
     */
    PARTIAL_LIQUIDATION((byte) 4, "PARTIAL_LIQUIDATION"),

    /**
     * DELIVERY
     */
    DELIVERY((byte) 5, "DELIVERY"),

    /**
     * DDH
     */
    DDH((byte) 6, "DDH"),

    /**
     * AUTO_CONVERSION
     */
    AUTO_CONVERSION((byte) 7, "AUTO_CONVERSION"),

    /**
     * XSTOCK_LIQUIDATION
     */
    XSTOCK_LIQUIDATION((byte) 8, "XSTOCK_LIQUIDATION"),

    /**
     * category
     */
    NO_VALUE((byte) -128, "category");

    private final byte wire;

    private final String description;

    Category(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<Category> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(NORMAL);
            case 1 -> Optional.of(TWAP);
            case 2 -> Optional.of(ADL);
            case 3 -> Optional.of(FULL_LIQUIDATION);
            case 4 -> Optional.of(PARTIAL_LIQUIDATION);
            case 5 -> Optional.of(DELIVERY);
            case 6 -> Optional.of(DDH);
            case 7 -> Optional.of(AUTO_CONVERSION);
            case 8 -> Optional.of(XSTOCK_LIQUIDATION);
            case -128 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
