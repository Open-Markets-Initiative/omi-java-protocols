package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * SubscriptionRequestType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubscriptionRequestType {

    /**
     * Subscribe
     */
    SUBSCRIBE('1'),

    /**
     * Unsubscribe
     */
    UNSUBSCRIBE('2'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~');

    private static final SubscriptionRequestType[] BY_WIRE = new SubscriptionRequestType[256];

    static {
        for (SubscriptionRequestType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SubscriptionRequestType(char wire) {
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
    public static SubscriptionRequestType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
