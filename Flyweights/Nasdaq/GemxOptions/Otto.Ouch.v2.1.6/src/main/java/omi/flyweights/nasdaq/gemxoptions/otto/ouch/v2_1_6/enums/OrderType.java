package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums;

/**
 * Defines the OrderType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderType {

    /**
     * Limit
     */
    LIMIT('L'),

    /**
     * Market
     */
    MARKET('M'),

    /**
     * Not Disclosed, in the Auction Notification
     */
    NOT_DISCLOSED('N');

    private static final OrderType[] BY_WIRE = new OrderType[256];

    static {
        for (OrderType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderType(char wire) {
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
    public static OrderType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
