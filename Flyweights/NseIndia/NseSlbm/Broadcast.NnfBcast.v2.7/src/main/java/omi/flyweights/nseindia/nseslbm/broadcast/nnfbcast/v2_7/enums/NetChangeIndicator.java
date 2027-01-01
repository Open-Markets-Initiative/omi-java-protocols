package omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

/**
 * Direction of the change of the order price from the last traded price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NetChangeIndicator {

    /**
     * Increase
     */
    INCREASE('+'),

    /**
     * Decrease
     */
    DECREASE('-'),

    /**
     * Equal to the previous value
     */
    NO_CHANGE(' ');

    private static final NetChangeIndicator[] BY_WIRE = new NetChangeIndicator[256];

    static {
        for (NetChangeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NetChangeIndicator(char wire) {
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
    public static NetChangeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
