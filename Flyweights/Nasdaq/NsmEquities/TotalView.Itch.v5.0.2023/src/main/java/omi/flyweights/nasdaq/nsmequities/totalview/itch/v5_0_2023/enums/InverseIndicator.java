package omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2023.enums;

/**
 * Indicates the directional relationship between the ETP and underlying index. Example: An ETP Leverage Factor of 3 and an Inverse value of 'Y' indicates the ETP will decrease by a value of 3.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InverseIndicator {

    /**
     * ETP is an Inverse ETP
     */
    INVERSE_ETP('Y'),

    /**
     * ETP is not an Inverse ETP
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
