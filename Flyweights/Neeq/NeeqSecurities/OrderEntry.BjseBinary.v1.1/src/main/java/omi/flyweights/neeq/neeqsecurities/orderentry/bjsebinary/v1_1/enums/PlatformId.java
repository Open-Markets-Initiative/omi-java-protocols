package omi.flyweights.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.enums;

/**
 * Platform number
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum PlatformId {

    /**
     * Fixed Income Platform
     */
    FIXED_INCOME_PLATFORM(2);

    private static final PlatformId[] VALUES = values();

    private final int wire;

    PlatformId(int wire) {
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
    public static PlatformId get(int wire) {
        for (PlatformId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
