package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums;

/**
 * Defines the AppStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AppStatus {

    /**
     * Recovery Service Resumed
     */
    RECOVERY_SERVICE_RESUMED((short) 1),

    /**
     * Recovery Service Not Available
     */
    RECOVERY_SERVICE_NOT_AVAILABLE((short) 2),

    /**
     * Realtime Channel To Indicate Service Non Availability Of A Partition Due To Order Cache Outage
     */
    REALTIME_CHANNEL_TO_INDICATE_SERVICE_NON_AVAILABILITY_OF_A_PARTITION_DUE_TO_ORDER_CACHE_OUTAGE((short) 3);

    private static final AppStatus[] BY_WIRE = new AppStatus[256];

    static {
        for (AppStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AppStatus(short wire) {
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
    public static AppStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
