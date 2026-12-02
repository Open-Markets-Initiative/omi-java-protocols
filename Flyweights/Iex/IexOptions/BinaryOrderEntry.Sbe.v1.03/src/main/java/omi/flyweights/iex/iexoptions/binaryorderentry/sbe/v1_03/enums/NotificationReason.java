package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * notificationReason
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum NotificationReason {

    /**
     * Threshold exceeded
     */
    THRESHOLD_EXCEEDED((byte) 0),

    /**
     * Market Maker Arbitrage or Intrinsic Value Check Failure
     */
    CHECK_FAILURE((byte) 1);

    private static final NotificationReason[] BY_WIRE = new NotificationReason[256];

    static {
        for (NotificationReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    NotificationReason(byte wire) {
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
    public static NotificationReason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
