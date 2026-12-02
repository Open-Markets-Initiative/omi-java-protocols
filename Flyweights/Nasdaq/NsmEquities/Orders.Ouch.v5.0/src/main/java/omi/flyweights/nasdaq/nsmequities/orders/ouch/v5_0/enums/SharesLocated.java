package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * Shares located for short sale order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SharesLocated {

    /**
     * yes
     */
    YES('Y'),

    /**
     * no (default)
     */
    NO('N');

    private static final SharesLocated[] BY_WIRE = new SharesLocated[256];

    static {
        for (SharesLocated value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SharesLocated(char wire) {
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
    public static SharesLocated get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
