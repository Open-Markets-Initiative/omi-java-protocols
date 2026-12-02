package omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.enums;

/**
 * Type Of Underlying
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfUnderlying {

    /**
     * Index
     */
    INDEX('X'),

    /**
     * Equities
     */
    EQUITIES('E');

    private static final TypeOfUnderlying[] BY_WIRE = new TypeOfUnderlying[256];

    static {
        for (TypeOfUnderlying value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TypeOfUnderlying(char wire) {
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
    public static TypeOfUnderlying get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
