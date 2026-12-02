package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Subscription status enum
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SubscriptionStatus {

    /**
     * Subscribed
     */
    SUBSCRIBED((short) 1),

    /**
     * Not Subscribed (Rejected)
     */
    NOT_SUBSCRIBED((short) 2);

    private static final SubscriptionStatus[] BY_WIRE = new SubscriptionStatus[256];

    static {
        for (SubscriptionStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SubscriptionStatus(short wire) {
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
    public static SubscriptionStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
