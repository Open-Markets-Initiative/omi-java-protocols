package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

/**
 * Partition ID.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum AppId {

    /**
     * System Suspended Unknown Instrument
     */
    SYSTEM_SUSPENDED_UNKNOWN_INSTRUMENT((byte) 0),

    /**
     * Partition 1
     */
    PARTITION_1((byte) 1),

    /**
     * Partition 2
     */
    PARTITION_2((byte) 2),

    /**
     * Partition 3
     */
    PARTITION_3((byte) 3);

    private static final AppId[] BY_WIRE = new AppId[256];

    static {
        for (AppId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    AppId(byte wire) {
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
    public static AppId get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
