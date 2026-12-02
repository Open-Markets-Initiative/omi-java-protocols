package omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v3_0_2013.enums;

/**
 * Indicates whether the security is an exchange traded product (ETP).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EtpFlag {

    /**
     * Instrument Is An Etp
     */
    INSTRUMENT_IS_AN_ETP('Y'),

    /**
     * Instrument Is Not An Etp
     */
    INSTRUMENT_IS_NOT_AN_ETP('N'),

    /**
     * Not Available
     */
    NOT_AVAILABLE(' ');

    private static final EtpFlag[] BY_WIRE = new EtpFlag[256];

    static {
        for (EtpFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EtpFlag(char wire) {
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
    public static EtpFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
