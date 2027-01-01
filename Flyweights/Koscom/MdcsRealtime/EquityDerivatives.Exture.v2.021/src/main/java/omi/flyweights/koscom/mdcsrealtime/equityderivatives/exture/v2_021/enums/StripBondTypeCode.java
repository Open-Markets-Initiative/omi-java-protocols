package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Strip Bond Type Code 1: General bond 2: Separation of Principal 3: Separation of Interest.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StripBondTypeCode {

    /**
     * General Bond
     */
    GENERAL_BOND('1'),

    /**
     * Separation Of Principal
     */
    SEPARATION_OF_PRINCIPAL('2'),

    /**
     * Separation Of Interest
     */
    SEPARATION_OF_INTEREST('3'),

    /**
     * Strip Bond Type Code null sentinel
     */
    NO_VALUE(' ');

    private static final StripBondTypeCode[] BY_WIRE = new StripBondTypeCode[256];

    static {
        for (StripBondTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StripBondTypeCode(char wire) {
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
    public static StripBondTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
