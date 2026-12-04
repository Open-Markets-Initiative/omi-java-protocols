package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v4_10.enums;

/**
 * sellRevisionFlag
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SellRevisionFlag {

    /**
     * New
     */
    NEW((short) 0),

    /**
     * Replacement
     */
    REPLACEMENT((short) 1),

    /**
     * Cancellation
     */
    CANCELLATION((short) 2),

    /**
     * sellRevisionFlag
     */
    NO_VALUE((short) 255);

    private static final SellRevisionFlag[] BY_WIRE = new SellRevisionFlag[256];

    static {
        for (SellRevisionFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SellRevisionFlag(short wire) {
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
    public static SellRevisionFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
