package omi.flyweights.asx.asxderivatives.t24.itch.v1_14.enums;

/**
 * For single session options only, “Y” indicates strike is active or is activated, “N” indicates strike is inactive or is deactivated.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Activated {

    /**
     * Strike is active
     */
    YES('Y'),

    /**
     * Strike is inactive
     */
    NO('N');

    private static final Activated[] BY_WIRE = new Activated[256];

    static {
        for (Activated value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Activated(char wire) {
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
    public static Activated get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
