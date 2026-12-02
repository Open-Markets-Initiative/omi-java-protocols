package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * 1000 = Liquidity Rate 5-15%; 1001 = Liquidity Rate 5-30%; 1002 = Mach Two 10 - 200%; 1003 = Custom Liquidity Rate
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TargetStrategy {

    /**
     * Liquidity Rate 5-15%
     */
    LIQUIDITY_RATE_515(1000),

    /**
     * Liquidity Rate 5-30%
     */
    LIQUIDITY_RATE_530(1001),

    /**
     * Mach Two 10 - 200%
     */
    MACH_TWO_10200(1002),

    /**
     * Custom Liquidity Rate
     */
    CUSTOM_LIQUIDITY_RATE(1003);

    private static final TargetStrategy[] VALUES = values();

    private final int wire;

    TargetStrategy(int wire) {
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
    public static TargetStrategy get(int wire) {
        for (TargetStrategy value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
