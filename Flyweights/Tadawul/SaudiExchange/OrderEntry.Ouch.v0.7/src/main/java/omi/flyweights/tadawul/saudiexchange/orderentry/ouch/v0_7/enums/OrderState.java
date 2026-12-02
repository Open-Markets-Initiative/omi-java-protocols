package omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.enums;

/**
 * Live or Dead. Order Accepted message is sent with value Dead for an IOC order which is accepted but then fails to execute. No further Cancelled message will be received for such an order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderState {

    /**
     * Live
     */
    LIVE('L'),

    /**
     * Dead
     */
    DEAD('D');

    private static final OrderState[] BY_WIRE = new OrderState[256];

    static {
        for (OrderState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderState(char wire) {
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
    public static OrderState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
