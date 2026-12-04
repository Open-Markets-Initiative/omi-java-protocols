package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums;

/**
 * spreadBuyConvention
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum SpreadBuyConvention {

    /**
     * USE_FAR_BID
     */
    USE_FAR_BID((byte) 1),

    /**
     * USE_NEAR_BID
     */
    USE_NEAR_BID((byte) -1);

    private static final SpreadBuyConvention[] BY_WIRE = new SpreadBuyConvention[256];

    static {
        for (SpreadBuyConvention value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    SpreadBuyConvention(byte wire) {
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
    public static SpreadBuyConvention get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
