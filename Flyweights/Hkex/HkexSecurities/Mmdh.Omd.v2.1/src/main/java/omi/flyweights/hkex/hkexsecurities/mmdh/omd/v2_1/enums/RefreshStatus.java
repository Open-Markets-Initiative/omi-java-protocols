package omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.enums;

/**
 * Status of the refresh response.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RefreshStatus {

    /**
     * Request Fully Processed
     */
    REQUEST_FULLY_PROCESSED((short) 0);

    private static final RefreshStatus[] BY_WIRE = new RefreshStatus[256];

    static {
        for (RefreshStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RefreshStatus(short wire) {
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
    public static RefreshStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
