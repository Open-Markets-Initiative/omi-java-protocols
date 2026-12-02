package omi.flyweights.currenex.currenexforex.esp.cbp.v9.enums;

/**
 * Subscription Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubscriptionType {

    /**
     * Subscribe
     */
    SUBSCRIBE('0'),

    /**
     * Unsubscribe
     */
    UNSUBSCRIBE('1'),

    /**
     * Resubscribe
     */
    RESUBSCRIBE('2');

    private static final SubscriptionType[] BY_WIRE = new SubscriptionType[256];

    static {
        for (SubscriptionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SubscriptionType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SubscriptionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
