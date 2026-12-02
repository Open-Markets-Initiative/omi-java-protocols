package omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums;

/**
 * Denotes whether the release time is anticipated or the release has been cancelled or postponed
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IpoQuotationReleaseQualifier {

    /**
     * Anticipated quotation release time, used when Nasdaq Market Operations initially enters the Ipo instrument for release
     */
    ANTICIPATED('A'),

    /**
     * Ipo release cancelled or postponed
     */
    CANCELLED('C');

    private static final IpoQuotationReleaseQualifier[] BY_WIRE = new IpoQuotationReleaseQualifier[256];

    static {
        for (IpoQuotationReleaseQualifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IpoQuotationReleaseQualifier(char wire) {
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
    public static IpoQuotationReleaseQualifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
