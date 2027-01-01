package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums;

/**
 * productType
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ProductType {

    /**
     * ALL
     */
    ALL((byte) 0),

    /**
     * OPTIONS
     */
    OPTIONS((byte) 1),

    /**
     * FUTURES
     */
    FUTURES((byte) 2),

    /**
     * COMBO_FUTURES
     */
    COMBO_FUTURES((byte) 3),

    /**
     * COMBO_OPTIONS
     */
    COMBO_OPTIONS((byte) 4),

    /**
     * SPOT
     */
    SPOT((byte) 5);

    private static final ProductType[] BY_WIRE = new ProductType[256];

    static {
        for (ProductType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ProductType(byte wire) {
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
    public static ProductType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
