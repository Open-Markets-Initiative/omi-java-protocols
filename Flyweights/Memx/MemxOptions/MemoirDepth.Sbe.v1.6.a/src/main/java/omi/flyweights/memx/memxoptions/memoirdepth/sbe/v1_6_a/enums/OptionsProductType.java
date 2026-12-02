package omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.enums;

/**
 * OptionsProductType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OptionsProductType {

    /**
     * EquityUnderlying
     */
    EQUITY_UNDERLYING((short) 0),

    /**
     * IndexUnderlying
     */
    INDEX_UNDERLYING((short) 1);

    private static final OptionsProductType[] BY_WIRE = new OptionsProductType[256];

    static {
        for (OptionsProductType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OptionsProductType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static OptionsProductType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
