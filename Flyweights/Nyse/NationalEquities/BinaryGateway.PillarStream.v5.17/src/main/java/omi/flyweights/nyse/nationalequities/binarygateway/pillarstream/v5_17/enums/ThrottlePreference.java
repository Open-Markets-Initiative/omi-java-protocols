package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * ThrottlePreference enum
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ThrottlePreference {

    /**
     * Queue orders when throttled
     */
    QUEUE_ORDERS((short) 0),

    /**
     * Reject orders when throttled
     */
    REJECT_ORDERS((short) 1);

    private static final ThrottlePreference[] BY_WIRE = new ThrottlePreference[256];

    static {
        for (ThrottlePreference value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ThrottlePreference(short wire) {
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
    public static ThrottlePreference get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
