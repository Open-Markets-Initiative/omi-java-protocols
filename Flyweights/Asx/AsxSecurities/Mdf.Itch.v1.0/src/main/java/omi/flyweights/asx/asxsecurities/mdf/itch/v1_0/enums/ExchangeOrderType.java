package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Exchange Order Type.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum ExchangeOrderType {

    /**
     * Undefined
     */
    UNDEFINED(0x0L),

    /**
     * Price Stabilisation
     */
    PRICE_STABILISATION(0x8L),

    /**
     * Centre Point
     */
    CENTRE_POINT(0x40L);

    private static final ExchangeOrderType[] VALUES = values();

    private final long wire;

    ExchangeOrderType(long wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ExchangeOrderType get(long wire) {
        for (ExchangeOrderType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
