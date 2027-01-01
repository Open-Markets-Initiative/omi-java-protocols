package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

/**
 * 0: Not applicable 1: Conversion 2: Write-off
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CoCosTypeCode {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('0'),

    /**
     * Conversion
     */
    CONVERSION('1'),

    /**
     * Write Off
     */
    WRITE_OFF('2');

    private static final CoCosTypeCode[] BY_WIRE = new CoCosTypeCode[256];

    static {
        for (CoCosTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CoCosTypeCode(char wire) {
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
    public static CoCosTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
