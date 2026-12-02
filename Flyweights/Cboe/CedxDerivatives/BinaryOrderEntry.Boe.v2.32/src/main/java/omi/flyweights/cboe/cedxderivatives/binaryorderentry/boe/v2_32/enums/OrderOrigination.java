package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums;

/**
 * Defines the OrderOrigination values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderOrigination {

    /**
     * (DEA). Indicates DEA activity (as deemed by MiFID II) is involved in this order.
     */
    DEA_INDICATES_DEA_ACTIVITY_AS_DEEMED_BY_MI_FID_II('5'),

    /**
     * Non-DEA. (default) Other values are unsupported and will be rejected.
     */
    NON_DEA('0');

    private static final OrderOrigination[] BY_WIRE = new OrderOrigination[256];

    static {
        for (OrderOrigination value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderOrigination(char wire) {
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
    public static OrderOrigination get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
