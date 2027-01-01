package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums;

/**
 * 4th character: dark-on-expiry for Periodic Auction Book and Dark Periodic Sweep orders
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DarkOnExpiry {

    /**
     * None (implied if 4th char is not specified)
     */
    NONE('N'),

    /**
     * Dark-on-Expiry
     */
    DARK_ON_EXPIRY('D');

    private static final DarkOnExpiry[] BY_WIRE = new DarkOnExpiry[256];

    static {
        for (DarkOnExpiry value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DarkOnExpiry(char wire) {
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
    public static DarkOnExpiry get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
