package omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.enums;

/**
 * Indicates if this symbol is tradable on MIAX in the current session: “A” = Active (tradable) on MIAX “I” = Inactive (not tradable) on MIAX
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ActiveOnMiax {

    /**
     * Activetradable On Miax
     */
    ACTIVE('A'),

    /**
     * Inactivenontradable On Miax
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
