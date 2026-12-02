package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums;

/**
 * Deferral/ Enrichment Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DeferralEnrichmentType {

    /**
     * Lmtf
     */
    LMTF('1'),

    /**
     * Datf
     */
    DATF('2'),

    /**
     * Volo
     */
    VOLO('3'),

    /**
     * Fwaf
     */
    FWAF('4'),

    /**
     * Idaf
     */
    IDAF('5'),

    /**
     * Volw
     */
    VOLW('6'),

    /**
     * Fulf
     */
    FULF('7'),

    /**
     * Fula
     */
    FULA('8'),

    /**
     * Fulv
     */
    FULV('9'),

    /**
     * Fulj
     */
    FULJ('V'),

    /**
     * Coaf
     */
    COAF('W'),

    /**
     * Not Applicable No Relevant Enrichment Type
     */
    NOT_APPLICABLE_NO_RELEVANT_ENRICHMENT_TYPE('-');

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
