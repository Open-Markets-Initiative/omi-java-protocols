package omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums;

/**
 * category
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Category {

    /**
     * NORMAL
     */
    NORMAL((byte) 0),

    /**
     * TWAP
     */
    TWAP((byte) 1),

    /**
     * ADL
     */
    ADL((byte) 2),

    /**
     * FULL_LIQUIDATION
     */
    FULL_LIQUIDATION((byte) 3),

    /**
     * PARTIAL_LIQUIDATION
     */
    PARTIAL_LIQUIDATION((byte) 4),

    /**
     * DELIVERY
     */
    DELIVERY((byte) 5),

    /**
     * DDH
     */
    DDH((byte) 6),

    /**
     * AUTO_CONVERSION
     */
    AUTO_CONVERSION((byte) 7),

    /**
     * XSTOCK_LIQUIDATION
     */
    XSTOCK_LIQUIDATION((byte) 8),

    /**
     * category
     */
    NO_VALUE((byte) -128);

    private static final Category[] BY_WIRE = new Category[256];

    static {
        for (Category value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    Category(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static Category get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
