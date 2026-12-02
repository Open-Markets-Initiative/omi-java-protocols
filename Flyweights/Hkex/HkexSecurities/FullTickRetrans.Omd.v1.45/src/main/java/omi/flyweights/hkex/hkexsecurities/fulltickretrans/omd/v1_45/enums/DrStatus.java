package omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_45.enums;

/**
 * Status during site failover.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum DrStatus {

    /**
     * Dr In Progress
     */
    DR_IN_PROGRESS(0x1L),

    /**
     * Dr Completed
     */
    DR_COMPLETED(0x2L);

    private static final DrStatus[] VALUES = values();

    private final long wire;

    DrStatus(long wire) {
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
    public static DrStatus get(long wire) {
        for (DrStatus value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
