package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums;

/**
 * Status subscription type.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SubscriptionRequestType {

    /**
     * Current Status
     */
    CURRENT_STATUS((short) 0),

    /**
     * Current Plus Subsequent Changes
     */
    CURRENT_PLUS_SUBSEQUENT_CHANGES((short) 1),

    /**
     * Cancel Status Subscription
     */
    CANCEL_STATUS_SUBSCRIPTION((short) 2);

    private static final SubscriptionRequestType[] BY_WIRE = new SubscriptionRequestType[256];

    static {
        for (SubscriptionRequestType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SubscriptionRequestType(short wire) {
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
    public static SubscriptionRequestType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
