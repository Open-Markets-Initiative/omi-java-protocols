package omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.enums;

/**
 * Y = new trades and corrections that affected this side of the trade, N = corrections that affected only contra side
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SideChanged {

    /**
     * New trades and corrections that affected this side of the trade
     */
    YES('Y'),

    /**
     * Corrections that affected only contra side
     */
    NO('N');

    private static final SideChanged[] BY_WIRE = new SideChanged[256];

    static {
        for (SideChanged value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SideChanged(char wire) {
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
    public static SideChanged get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
