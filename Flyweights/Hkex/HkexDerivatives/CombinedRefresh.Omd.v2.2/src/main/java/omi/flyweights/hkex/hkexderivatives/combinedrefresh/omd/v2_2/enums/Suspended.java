package omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_2.enums;

/**
 * Defines if the commodity or instrument class is suspended or not
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Suspended {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

    private static final Suspended[] BY_WIRE = new Suspended[256];

    static {
        for (Suspended value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Suspended(char wire) {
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
    public static Suspended get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
