package omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums;

/**
 * Identifies whether the stock is eligible to participate in the Market On Close session each day.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MocEligible {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * Default
     */
    NO('N');

    private static final MocEligible[] BY_WIRE = new MocEligible[256];

    static {
        for (MocEligible value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MocEligible(char wire) {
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
    public static MocEligible get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
