package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums;

/**
 * productGroup
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ProductGroup {

    /**
     * CURRENCY
     */
    CURRENCY((byte) 0),

    /**
     * EQUITY
     */
    EQUITY((byte) 1),

    /**
     * ENERGY
     */
    ENERGY((byte) 2),

    /**
     * METALS
     */
    METALS((byte) 3),

    /**
     * INTEREST_RATE
     */
    INTEREST_RATE((byte) 4),

    /**
     * AGRICULTURE
     */
    AGRICULTURE((byte) 5),

    /**
     * CRYPTO
     */
    CRYPTO((byte) 6);

    private static final ProductGroup[] BY_WIRE = new ProductGroup[256];

    static {
        for (ProductGroup value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ProductGroup(byte wire) {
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
    public static ProductGroup get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
