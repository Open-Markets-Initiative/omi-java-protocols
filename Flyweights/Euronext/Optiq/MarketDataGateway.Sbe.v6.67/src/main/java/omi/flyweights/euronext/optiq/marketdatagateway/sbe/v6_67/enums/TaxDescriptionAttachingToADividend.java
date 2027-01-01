package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_67.enums;

/**
 * taxDescriptionAttachingToADividend
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TaxDescriptionAttachingToADividend {

    /**
     * Deduced_at_Source
     */
    DEDUCED_AT_SOURCE('D'),

    /**
     * taxDescriptionAttachingToADividend
     */
    NO_VALUE('0');

    private static final TaxDescriptionAttachingToADividend[] BY_WIRE = new TaxDescriptionAttachingToADividend[256];

    static {
        for (TaxDescriptionAttachingToADividend value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TaxDescriptionAttachingToADividend(char wire) {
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
    public static TaxDescriptionAttachingToADividend get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
