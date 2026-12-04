package omi.flyweights.miax.emeraldoptions.topofmarket.mach.v1_3_a.enums;

/**
 * Indicates if this symbol is tradable on Emerald in the current session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ActiveOnMiax {

    /**
     * Active (tradable) on Emerald
     */
    ACTIVE('A'),

    /**
     * Inactive (not tradable) on Emerald
     */
    INACTIVE('I');

    private static final ActiveOnMiax[] BY_WIRE = new ActiveOnMiax[256];

    static {
        for (ActiveOnMiax value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ActiveOnMiax(char wire) {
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
    public static ActiveOnMiax get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
