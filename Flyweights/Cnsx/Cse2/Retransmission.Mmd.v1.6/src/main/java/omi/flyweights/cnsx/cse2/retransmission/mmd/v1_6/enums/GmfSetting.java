package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums;

/**
 * "Y" for GMF enabled, "N" for GMF disabled.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GmfSetting {

    /**
     * Gmf Enabled
     */
    GMF_ENABLED('Y'),

    /**
     * Gmf Disabled
     */
    GMF_DISABLED('N');

    private static final GmfSetting[] BY_WIRE = new GmfSetting[256];

    static {
        for (GmfSetting value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    GmfSetting(char wire) {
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
    public static GmfSetting get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
