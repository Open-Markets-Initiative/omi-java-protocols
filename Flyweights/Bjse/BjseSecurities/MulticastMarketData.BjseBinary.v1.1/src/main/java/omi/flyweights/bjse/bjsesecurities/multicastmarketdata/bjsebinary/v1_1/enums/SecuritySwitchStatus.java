package omi.flyweights.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.enums;

/**
 * Switch status
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SecuritySwitchStatus {

    /**
     * No
     */
    NO(0),

    /**
     * Yes
     */
    YES(1);

    private static final SecuritySwitchStatus[] VALUES = values();

    private final int wire;

    SecuritySwitchStatus(int wire) {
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
    public static SecuritySwitchStatus get(int wire) {
        for (SecuritySwitchStatus value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
