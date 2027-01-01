package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

/**
 * MB_Type Code 1:Offering Regional Bond 2:Regional Development Bond 3:City Railroad Bond 4:Other MB 5:Others
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MbTypeCode {

    /**
     * Offering Regional Bond
     */
    OFFERING_REGIONAL_BOND('1'),

    /**
     * Regional Development Bond
     */
    REGIONAL_DEVELOPMENT_BOND('2'),

    /**
     * City Railroad Bond
     */
    CITY_RAILROAD_BOND('3'),

    /**
     * Other Mb
     */
    OTHER_MB('4'),

    /**
     * Others
     */
    OTHERS('5'),

    /**
     * Mb Type Code null sentinel
     */
    NO_VALUE(' ');

    private static final MbTypeCode[] BY_WIRE = new MbTypeCode[256];

    static {
        for (MbTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MbTypeCode(char wire) {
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
    public static MbTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
