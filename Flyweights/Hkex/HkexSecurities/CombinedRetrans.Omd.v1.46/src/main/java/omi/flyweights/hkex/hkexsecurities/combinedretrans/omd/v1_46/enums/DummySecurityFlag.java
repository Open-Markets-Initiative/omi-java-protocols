package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_46.enums;

/**
 * Dummy Security Flag.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DummySecurityFlag {

    /**
     * Dummy Security
     */
    DUMMY_SECURITY('Y'),

    /**
     * Normal Security
     */
    NORMAL_SECURITY('N');

    private static final DummySecurityFlag[] BY_WIRE = new DummySecurityFlag[256];

    static {
        for (DummySecurityFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DummySecurityFlag(char wire) {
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
    public static DummySecurityFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
