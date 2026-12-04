package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * The order's lifetime
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderLifetime {

    /**
     * Day
     */
    DAY('D'),

    /**
     * Good till cancel
     */
    GOOD_TILL_CANCEL('C'),

    /**
     * Good till date
     */
    GOOD_TILL_DATE('E');

    private static final OrderLifetime[] BY_WIRE = new OrderLifetime[256];

    static {
        for (OrderLifetime value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderLifetime(char wire) {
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
    public static OrderLifetime get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
