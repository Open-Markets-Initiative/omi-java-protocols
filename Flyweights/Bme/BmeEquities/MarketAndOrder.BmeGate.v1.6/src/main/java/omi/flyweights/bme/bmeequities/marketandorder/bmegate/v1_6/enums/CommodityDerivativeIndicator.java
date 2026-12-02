package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Commodity Derivative Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CommodityDerivativeIndicator {

    /**
     * Commodity Derivative
     */
    COMMODITY_DERIVATIVE('S'),

    /**
     * Non Derivative
     */
    NON_DERIVATIVE('N'),

    /**
     * Derivative
     */
    DERIVATIVE('D');

    private static final CommodityDerivativeIndicator[] BY_WIRE = new CommodityDerivativeIndicator[256];

    static {
        for (CommodityDerivativeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CommodityDerivativeIndicator(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static CommodityDerivativeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
