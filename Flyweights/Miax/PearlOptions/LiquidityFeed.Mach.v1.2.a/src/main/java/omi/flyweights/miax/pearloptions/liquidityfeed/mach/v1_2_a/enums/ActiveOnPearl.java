package omi.flyweights.miax.pearloptions.liquidityfeed.mach.v1_2_a.enums;

/**
 * Indicates if this symbol is tradable on MIAX in the current session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ActiveOnPearl {

    /**
     * Active (tradable) on Pearl
     */
    ACTIVE('A'),

    /**
     * Inactive (not tradable) on Pearl
     */
    INACTIVE('I');

    private static final ActiveOnPearl[] BY_WIRE = new ActiveOnPearl[256];

    static {
        for (ActiveOnPearl value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ActiveOnPearl(char wire) {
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
    public static ActiveOnPearl get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
