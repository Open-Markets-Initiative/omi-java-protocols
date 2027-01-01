package omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums;

/**
 * Indicates a dark Contra Midpoint Only Plus to Contra Midpoint Only Plus execution.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsMidOnly {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * Default
     */
    NO('N');

    private static final IsMidOnly[] BY_WIRE = new IsMidOnly[256];

    static {
        for (IsMidOnly value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsMidOnly(char wire) {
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
    public static IsMidOnly get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
