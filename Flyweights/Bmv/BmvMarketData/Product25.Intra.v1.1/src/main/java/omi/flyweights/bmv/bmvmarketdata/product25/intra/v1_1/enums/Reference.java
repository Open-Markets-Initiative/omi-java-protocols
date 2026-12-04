package omi.flyweights.bmv.bmvmarketdata.product25.intra.v1_1.enums;

/**
 * N – Prior, “ ” – W/O Price, V – Adjusted Nominal Value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Reference {

    /**
     * N - Prior
     */
    PREVIOUS('N'),

    /**
     * Adjusted
     */
    ADJUSTED('J'),

    /**
     * Adjusted Nominal Value
     */
    ADJUSTED_NOMINAL_VALUE('V'),

    /**
     * Without Price
     */
    WITHOUT_PRICE(' ');

    private static final Reference[] BY_WIRE = new Reference[256];

    static {
        for (Reference value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Reference(char wire) {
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
    public static Reference get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
