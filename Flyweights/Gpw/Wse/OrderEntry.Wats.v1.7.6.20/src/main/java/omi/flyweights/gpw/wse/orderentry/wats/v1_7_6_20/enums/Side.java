package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Indicates the order's side (buy or sell)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Side {

    /**
     * Indicates a buy-side order
     */
    BUY((short) 1),

    /**
     * Indicates a sell-side order
     */
    SELL((short) 2);

    private static final Side[] BY_WIRE = new Side[256];

    static {
        for (Side value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Side(short wire) {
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
    public static Side get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
