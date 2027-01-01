package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Small &amp; Medium Sized Business (only for KOSDAQ).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SmallMediumSizedBusiness {

    /**
     * Y
     */
    YES('Y'),

    /**
     * N
     */
    NO('N');

    private static final SmallMediumSizedBusiness[] BY_WIRE = new SmallMediumSizedBusiness[256];

    static {
        for (SmallMediumSizedBusiness value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SmallMediumSizedBusiness(char wire) {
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
    public static SmallMediumSizedBusiness get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
