package omi.flyweights.bmv.bmvmarketdata.product24.intra.v1_1.enums;

/**
 * N – Mexican currency D-Dollar
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CurrencyType {

    /**
     * Mexican Currency
     */
    MEXICAN_CURRENCY('N'),

    /**
     * Dollar
     */
    DOLLAR('D');

    private static final CurrencyType[] BY_WIRE = new CurrencyType[256];

    static {
        for (CurrencyType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CurrencyType(char wire) {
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
    public static CurrencyType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
