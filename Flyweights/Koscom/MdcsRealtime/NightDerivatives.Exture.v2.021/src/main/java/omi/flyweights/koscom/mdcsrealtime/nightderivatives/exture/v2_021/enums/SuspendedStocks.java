package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * Suspended Stocks.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SuspendedStocks {

    /**
     * Y
     */
    YES('Y'),

    /**
     * N
     */
    NO('N');

    private static final SuspendedStocks[] BY_WIRE = new SuspendedStocks[256];

    static {
        for (SuspendedStocks value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SuspendedStocks(char wire) {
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
    public static SuspendedStocks get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
