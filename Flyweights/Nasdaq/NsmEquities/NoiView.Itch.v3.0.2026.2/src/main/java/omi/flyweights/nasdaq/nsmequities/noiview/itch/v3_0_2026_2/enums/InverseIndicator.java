package omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.enums;

/**
 * Directional relationship between ETP and underlying index
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InverseIndicator {

    /**
     * Inverse Etp
     */
    INVERSE_ETP('Y'),

    /**
     * Not Inverse Etp
     */
    NOT_INVERSE_ETP('N');

    private static final InverseIndicator[] BY_WIRE = new InverseIndicator[256];

    static {
        for (InverseIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InverseIndicator(char wire) {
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
    public static InverseIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
