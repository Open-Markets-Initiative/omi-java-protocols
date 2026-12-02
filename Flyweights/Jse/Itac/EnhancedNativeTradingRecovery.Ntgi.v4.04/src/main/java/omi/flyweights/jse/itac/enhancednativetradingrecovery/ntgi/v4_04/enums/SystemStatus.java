package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums;

/**
 * Status of the partition
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SystemStatus {

    /**
     * Recovery Service Resumed
     */
    RECOVERY_SERVICE_RESUMED((short) 1),

    /**
     * Recovery Service Unavailable
     */
    RECOVERY_SERVICE_UNAVAILABLE((short) 2),

    /**
     * Partition Suspended
     */
    PARTITION_SUSPENDED((short) 3);

    private static final SystemStatus[] BY_WIRE = new SystemStatus[256];

    static {
        for (SystemStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SystemStatus(short wire) {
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
    public static SystemStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
