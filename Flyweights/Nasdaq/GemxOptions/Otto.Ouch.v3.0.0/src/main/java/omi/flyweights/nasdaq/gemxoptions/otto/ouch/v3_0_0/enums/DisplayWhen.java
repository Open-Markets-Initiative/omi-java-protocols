package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums;

/**
 * I=Immediate, E=Exhaust, N=N/A
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DisplayWhen {

    /**
     * Immediate
     */
    IMMEDIATE('I'),

    /**
     * Exhaust
     */
    EXHAUST('E'),

    /**
     * N/A
     */
    NOT_APPLICABLE('N');

    private static final DisplayWhen[] BY_WIRE = new DisplayWhen[256];

    static {
        for (DisplayWhen value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DisplayWhen(char wire) {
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
    public static DisplayWhen get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
