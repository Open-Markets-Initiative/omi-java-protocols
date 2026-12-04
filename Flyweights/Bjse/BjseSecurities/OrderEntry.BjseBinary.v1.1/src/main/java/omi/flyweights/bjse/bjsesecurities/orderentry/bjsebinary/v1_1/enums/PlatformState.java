package omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums;

/**
 * Platform state
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum PlatformState {

    /**
     * Pre Open
     */
    PRE_OPEN(0),

    /**
     * Open
     */
    OPEN(2),

    /**
     * Halt
     */
    HALT(3),

    /**
     * Close
     */
    CLOSE(4);

    private static final PlatformState[] VALUES = values();

    private final int wire;

    PlatformState(int wire) {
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
    public static PlatformState get(int wire) {
        for (PlatformState value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
