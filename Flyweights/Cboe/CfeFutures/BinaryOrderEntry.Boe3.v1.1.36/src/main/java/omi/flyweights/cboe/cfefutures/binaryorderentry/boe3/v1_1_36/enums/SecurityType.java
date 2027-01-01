package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_36.enums;

/**
 * 6th character: Security Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityType {

    /**
     * Cancel orders (Futures only)
     */
    FUTURES_ONLY('F'),

    /**
     * Cancel orders (Options only)
     */
    OPTIONS_ONLY('O'),

    /**
     * Cancel All Futures and Options orders (default)
     */
    ALL_FUTURES_AND_OPTIONS('A');

    private static final SecurityType[] BY_WIRE = new SecurityType[256];

    static {
        for (SecurityType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityType(char wire) {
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
    public static SecurityType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
