package omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.enums;

/**
 * EFN Indicator (Bonds Specific Data).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfnFlag {

    /**
     * Efn
     */
    EFN('Y'),

    /**
     * Non Efn
     */
    NON_EFN('N');

    private static final EfnFlag[] BY_WIRE = new EfnFlag[256];

    static {
        for (EfnFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EfnFlag(char wire) {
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
    public static EfnFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
