package omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums;

/**
 * Flag to indicate this is official settlement price or not
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsOfficial {

    /**
     * Official Settlement Price
     */
    YES('Y'),

    /**
     * Not Official Settlement Price
     */
    NO('N');

    private static final IsOfficial[] BY_WIRE = new IsOfficial[256];

    static {
        for (IsOfficial value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsOfficial(char wire) {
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
    public static IsOfficial get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
