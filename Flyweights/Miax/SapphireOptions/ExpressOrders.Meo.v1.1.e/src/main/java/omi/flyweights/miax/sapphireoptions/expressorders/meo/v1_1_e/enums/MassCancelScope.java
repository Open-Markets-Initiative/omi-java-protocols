package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_e.enums;

/**
 * Mass cancel scope
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassCancelScope {

    /**
     * Mass-Cancel all open Simple Binary Orders (AR and Standard Binary DAY) and block all subsequent Simple and Complex Binary Orders (including immediate orders)
     */
    MASS_CANCEL_ALL_OPEN_SIMPLE_BINARY_ORDERS_AR_AND_STANDARD_BINARY_DAY_AND_BLOCK_ALL_SUBSEQUENT_SIMPLE_AND_COMPLEX_BINARY_ORDERS('A'),

    /**
     * Mass-Cancel all open Simple Binary Orders. All subsequent Simple Binary Orders will be blocked, however immediate orders (Standard and Complex Binary) will not be blocked
     */
    MASS_CANCEL_ALL_OPEN_SIMPLE_BINARY_ORDERS('D');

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
