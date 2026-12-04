package omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums;

/**
 * Class Fee Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClassFeeType {

    /**
     * Conventional Fee Based
     */
    CONVENTIONAL_FEE_BASED('C'),

    /**
     * Maker Taker Fee Based
     */
    MAKER_TAKER_FEE_BASED('M');

    private static final ClassFeeType[] BY_WIRE = new ClassFeeType[256];

    static {
        for (ClassFeeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClassFeeType(char wire) {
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
    public static ClassFeeType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
