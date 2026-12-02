package omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2017.enums;

/**
 * Anticipated quotation release time. This value would be used when NASDAQ Market Operations initially enters the IPO instrument for release.IPO release canceled/postponed.This value would be used when NASDAQ Market Operations cancels or postpones the release of the IPO instrument.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IpoQuotationReleaseQualifier {

    /**
     * This value would be used when Nasdaq Market Operations initially enters the IPO instrument for release
     */
    ANTICIPATED_QUOTATION_RELEASE_TIME('A'),

    /**
     * This value would be used when Nasdaq Market Operations cancels or postpones the release of the new IPO instrument
     */
    IPO_RELEASE_CANCELED_OR_POSTPONED('C');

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
