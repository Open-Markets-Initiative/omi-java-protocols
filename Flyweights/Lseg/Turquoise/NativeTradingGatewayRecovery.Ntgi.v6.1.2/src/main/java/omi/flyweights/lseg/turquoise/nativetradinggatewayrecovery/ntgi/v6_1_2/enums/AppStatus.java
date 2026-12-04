package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

/**
 * Availability of the recovery service for the partition.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum AppStatus {

    /**
     * Recovery Service Resumed
     */
    RECOVERY_SERVICE_RESUMED((byte) 1),

    /**
     * Recovery Service Not Available
     */
    RECOVERY_SERVICE_NOT_AVAILABLE((byte) 2);

    private static final AppStatus[] BY_WIRE = new AppStatus[256];

    static {
        for (AppStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    AppStatus(byte wire) {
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
    public static AppStatus get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
