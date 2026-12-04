package omi.flyweights.bmv.bmvmarketdata.product26.intra.v1_1.enums;

/**
 * "C"- Purchase "V"- Sale
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfWarrant {

    /**
     * Purchase
     */
    PURCHASE('C'),

    /**
     * Sale
     */
    SALE('V');

    private static final TypeOfWarrant[] BY_WIRE = new TypeOfWarrant[256];

    static {
        for (TypeOfWarrant value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TypeOfWarrant(char wire) {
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
    public static TypeOfWarrant get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
