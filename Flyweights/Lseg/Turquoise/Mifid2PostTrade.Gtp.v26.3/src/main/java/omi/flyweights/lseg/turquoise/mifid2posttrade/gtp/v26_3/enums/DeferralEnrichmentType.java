package omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums;

/**
 * Deferral/ Enrichment Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DeferralEnrichmentType {

    /**
     * Not Applicable/No Relevant Enrichment Type
     */
    NOT_APPLICABLE('-');

    private static final DeferralEnrichmentType[] BY_WIRE = new DeferralEnrichmentType[256];

    static {
        for (DeferralEnrichmentType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DeferralEnrichmentType(char wire) {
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
    public static DeferralEnrichmentType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
