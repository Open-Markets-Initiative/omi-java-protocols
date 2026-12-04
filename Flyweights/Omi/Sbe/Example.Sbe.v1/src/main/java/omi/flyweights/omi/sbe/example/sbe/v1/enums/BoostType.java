package omi.flyweights.omi.sbe.example.sbe.v1.enums;

/**
 * BoostType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BoostType {

    /**
     * TURBO
     */
    TURBO('T'),

    /**
     * SUPERCHARGER
     */
    SUPERCHARGER('S'),

    /**
     * NITROUS
     */
    NITROUS('N'),

    /**
     * KERS
     */
    KERS('K');

    private static final BoostType[] BY_WIRE = new BoostType[256];

    static {
        for (BoostType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BoostType(char wire) {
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
    public static BoostType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
