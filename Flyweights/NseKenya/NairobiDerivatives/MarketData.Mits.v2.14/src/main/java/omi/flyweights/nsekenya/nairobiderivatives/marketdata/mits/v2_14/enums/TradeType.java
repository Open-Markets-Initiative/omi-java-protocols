package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

/**
 * Specifies the type of trade that took place.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TradeType {

    /**
     * Normal
     */
    NORMAL(0),

    /**
     * Odd
     */
    ODD(1);

    private static final TradeType[] VALUES = values();

    private final int wire;

    TradeType(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TradeType get(int wire) {
        for (TradeType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
