package omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.enums;

/**
 * Index or market information source.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IndexSource {

    /**
     * Csi And Ces
     */
    CSI_AND_CES('C'),

    /**
     * Hsi
     */
    HSI('H'),

    /**
     * S And P
     */
    S_AND_P('S');

    private static final IndexSource[] BY_WIRE = new IndexSource[256];

    static {
        for (IndexSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IndexSource(char wire) {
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
    public static IndexSource get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
