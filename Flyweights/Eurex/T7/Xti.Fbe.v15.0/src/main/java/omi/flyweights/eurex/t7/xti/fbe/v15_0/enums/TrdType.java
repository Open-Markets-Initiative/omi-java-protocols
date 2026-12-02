package omi.flyweights.eurex.t7.xti.fbe.v15_0.enums;

/**
 * Defines the TrdType values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TrdType {

    /**
     * OTC
     */
    OTC(54),

    /**
     * Large in scale
     */
    LIS(1005),

    /**
     * Eurex/Xetra Enlight triggered trade
     */
    ENLIGHT(1006),

    /**
     * No Value
     */
    NO_VALUE(65535);

    private static final TrdType[] VALUES = values();

    private final int wire;

    TrdType(int wire) {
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
    public static TrdType get(int wire) {
        for (TrdType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
