package omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums;

/**
 * (Option) Rights_Type Code C: Call P: Put.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionRightsTypeCode {

    /**
     * Call
     */
    CALL('C'),

    /**
     * Put
     */
    PUT('P');

    private static final OptionRightsTypeCode[] BY_WIRE = new OptionRightsTypeCode[256];

    static {
        for (OptionRightsTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OptionRightsTypeCode(char wire) {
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
    public static OptionRightsTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
