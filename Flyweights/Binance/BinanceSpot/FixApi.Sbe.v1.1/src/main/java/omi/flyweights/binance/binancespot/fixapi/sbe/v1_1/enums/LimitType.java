package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums;

/**
 * LimitType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LimitType {

    /**
     * OrderLimit
     */
    ORDER_LIMIT('1'),

    /**
     * MessageLimit
     */
    MESSAGE_LIMIT('2'),

    /**
     * SubscriptionLimit
     */
    SUBSCRIPTION_LIMIT('3'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~');

    private static final LimitType[] BY_WIRE = new LimitType[256];

    static {
        for (LimitType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LimitType(char wire) {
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
    public static LimitType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
