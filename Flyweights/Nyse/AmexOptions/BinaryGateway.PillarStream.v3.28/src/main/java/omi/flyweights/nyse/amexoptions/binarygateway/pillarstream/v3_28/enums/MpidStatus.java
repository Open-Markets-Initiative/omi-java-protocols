package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums;

/**
 * Status of the MPID
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MpidStatus {

    /**
     * MPID is active
     */
    ACTIVE((short) 1),

    /**
     * MPID is inactive
     */
    INACTIVE((short) 2),

    /**
     * MPID is in prospect status
     */
    PROSPECT((short) 3);

    private static final MpidStatus[] BY_WIRE = new MpidStatus[256];

    static {
        for (MpidStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MpidStatus(short wire) {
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
    public static MpidStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
