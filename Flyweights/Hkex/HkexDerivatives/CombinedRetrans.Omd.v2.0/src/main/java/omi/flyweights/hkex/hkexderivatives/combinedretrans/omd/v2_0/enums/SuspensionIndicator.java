package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.enums;

/**
 * Indicates if the instrument is suspended or not
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SuspensionIndicator {

    /**
     * Suspended For Trading
     */
    SUSPENDED_FOR_TRADING((short) 1),

    /**
     * Not Suspended
     */
    NOT_SUSPENDED((short) 2);

    private static final SuspensionIndicator[] BY_WIRE = new SuspensionIndicator[256];

    static {
        for (SuspensionIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SuspensionIndicator(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SuspensionIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
