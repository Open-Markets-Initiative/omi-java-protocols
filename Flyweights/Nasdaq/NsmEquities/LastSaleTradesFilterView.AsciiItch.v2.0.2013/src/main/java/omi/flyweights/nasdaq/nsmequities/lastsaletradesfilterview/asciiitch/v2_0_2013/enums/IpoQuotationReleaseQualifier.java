package omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v2_0_2013.enums;

/**
 * IPO Quotation Release Qualifier.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IpoQuotationReleaseQualifier {

    /**
     * Anticipated quotation release time
     */
    ANTICIPATED('A'),

    /**
     * IPO release canceled/postponed
     */
    CANCELED_POSTPONED('C');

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
