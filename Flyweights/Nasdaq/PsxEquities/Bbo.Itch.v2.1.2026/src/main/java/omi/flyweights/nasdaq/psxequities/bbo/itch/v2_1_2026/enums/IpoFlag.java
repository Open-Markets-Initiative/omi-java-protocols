package omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2026.enums;

/**
 * Indicates if the NASDAQ security is set up for IPO release. This field is intended to help NASDAQ market participant firms comply with FINRA Rule 5131(b).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IpoFlag {

    /**
     * NASDAQ listed instrument is set up as a new IPO security
     */
    NEW_IPO_SECURITY('Y'),

    /**
     * NASDAQ listed instrument is not set up as a new IPO security
     */
    NOT_NEW_IPO_SECURITY('N'),

    /**
     * Nasdaq listed instrument is a non-IPO new listed security
     */
    NON_IPO_NEW_LISTED_SECURITY('Z'),

    /**
     * Not available
     */
    NA(' ');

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
