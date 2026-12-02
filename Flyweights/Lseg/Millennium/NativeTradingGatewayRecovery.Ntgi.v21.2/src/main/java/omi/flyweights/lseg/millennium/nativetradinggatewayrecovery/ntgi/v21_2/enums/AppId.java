package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums;

/**
 * App ID this message relates to.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AppId {

    /**
     * System Suspended Unknown Instrument
     */
    SYSTEM_SUSPENDED_UNKNOWN_INSTRUMENT((short) 0),

    /**
     * Partition 1
     */
    PARTITION_1((short) 1),

    /**
     * Partition 2
     */
    PARTITION_2((short) 2),

    /**
     * Partition 3
     */
    PARTITION_3((short) 3),

    /**
     * Partition 4
     */
    PARTITION_4((short) 4);

    private static final AppId[] BY_WIRE = new AppId[256];

    static {
        for (AppId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AppId(short wire) {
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
    public static AppId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
