package omi.flyweights.miax.pearloptions.expressorders.meo.v2_1_a.enums;

/**
 * Mass cancel scope
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassCancelScope {

    /**
     * Mass-Cancel all open Binary Orders and block all subsequent Binary Orders (including immediate orders)
     */
    MASS_CANCEL_ALL_OPEN_BINARY_ORDERS_AND_BLOCK_ALL_SUBSEQUENT_BINARY_ORDERS('A'),

    /**
     * Mass-Cancel all open Binary Orders. All subsequent Binary Orders will be blocked except immediate orders
     */
    MASS_CANCEL_ALL_OPEN_BINARY_ORDERS('D');

    private static final MassCancelScope[] BY_WIRE = new MassCancelScope[256];

    static {
        for (MassCancelScope value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MassCancelScope(char wire) {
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
    public static MassCancelScope get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
