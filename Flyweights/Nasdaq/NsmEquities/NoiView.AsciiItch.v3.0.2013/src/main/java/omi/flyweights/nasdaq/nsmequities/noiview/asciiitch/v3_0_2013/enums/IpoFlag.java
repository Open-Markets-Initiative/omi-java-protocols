package omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v3_0_2013.enums;

/**
 * Indicates if the NASDAQ security is set up for IPO release.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IpoFlag {

    /**
     * Nasdaq Listed Instrument Is Set Up As A New Ipo Security
     */
    NASDAQ_LISTED_INSTRUMENT_IS_SET_UP_AS_A_NEW_IPO_SECURITY('Y'),

    /**
     * Nasdaq Listed Instrument Is Not Set Up As A New Ipo Security
     */
    NASDAQ_LISTED_INSTRUMENT_IS_NOT_SET_UP_AS_A_NEW_IPO_SECURITY('N'),

    /**
     * Not Available
     */
    NOT_AVAILABLE(' ');

    private static final IpoFlag[] BY_WIRE = new IpoFlag[256];

    static {
        for (IpoFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IpoFlag(char wire) {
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
    public static IpoFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
