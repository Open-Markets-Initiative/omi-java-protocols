package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Abnormal Rise.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AbnormalRise {

    /**
     * Y
     */
    YES('Y'),

    /**
     * N
     */
    NO('N');

    private static final AbnormalRise[] BY_WIRE = new AbnormalRise[256];

    static {
        for (AbnormalRise value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AbnormalRise(char wire) {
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
    public static AbnormalRise get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
