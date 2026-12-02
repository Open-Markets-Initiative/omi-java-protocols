package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * mpidStatus
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MpidStatus {

    /**
     * Active
     */
    ACTIVE((byte) 1),

    /**
     * Inactive
     */
    INACTIVE((byte) 2);

    private static final MpidStatus[] BY_WIRE = new MpidStatus[256];

    static {
        for (MpidStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MpidStatus(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MpidStatus get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
