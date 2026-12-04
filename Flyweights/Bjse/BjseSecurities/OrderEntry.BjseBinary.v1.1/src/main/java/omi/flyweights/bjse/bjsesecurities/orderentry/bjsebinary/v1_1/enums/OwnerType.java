package omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums;

/**
 * Order owner type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum OwnerType {

    /**
     * Individual Investor
     */
    INDIVIDUAL_INVESTOR(1),

    /**
     * Exchange
     */
    EXCHANGE(101),

    /**
     * Member
     */
    MEMBER(102),

    /**
     * Institutional Investor
     */
    INSTITUTIONAL_INVESTOR(103),

    /**
     * Proprietary Trading
     */
    PROPRIETARY_TRADING(104),

    /**
     * Liquidity Provider
     */
    LIQUIDITY_PROVIDER(105),

    /**
     * Clearing Firm
     */
    CLEARING_FIRM(106);

    private static final OwnerType[] VALUES = values();

    private final int wire;

    OwnerType(int wire) {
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
    public static OwnerType get(int wire) {
        for (OwnerType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
