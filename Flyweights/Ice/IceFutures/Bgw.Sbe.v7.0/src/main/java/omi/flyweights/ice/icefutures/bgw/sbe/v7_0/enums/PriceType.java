package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * priceType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceType {

    /**
     * PerContract
     */
    PER_CONTRACT((short) 2),

    /**
     * FixedCabinetTradePrice
     */
    FIXED_CABINET_TRADE_PRICE((short) 10),

    /**
     * FixedRate
     */
    FIXED_RATE((short) 100),

    /**
     * NPV
     */
    NPV((short) 101),

    /**
     * RateDifferential
     */
    RATE_DIFFERENTIAL((short) 102),

    /**
     * NPVDifferential
     */
    NPV_DIFFERENTIAL((short) 103),

    /**
     * priceType
     */
    NO_VALUE((short) 255);

    private static final PriceType[] BY_WIRE = new PriceType[256];

    static {
        for (PriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PriceType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
