package omi.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums;

import java.util.Optional;

/**
 * Deferral/ Enrichment Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DeferralEnrichmentType {

    /**
     * Lmtf
     */
    LMTF('1', "Lmtf"),

    /**
     * Datf
     */
    DATF('2', "Datf"),

    /**
     * Volo
     */
    VOLO('3', "Volo"),

    /**
     * Fwaf
     */
    FWAF('4', "Fwaf"),

    /**
     * Idaf
     */
    IDAF('5', "Idaf"),

    /**
     * Volw
     */
    VOLW('6', "Volw"),

    /**
     * Fulf
     */
    FULF('7', "Fulf"),

    /**
     * Fula
     */
    FULA('8', "Fula"),

    /**
     * Fulv
     */
    FULV('9', "Fulv"),

    /**
     * Fulj
     */
    FULJ('V', "Fulj"),

    /**
     * Coaf
     */
    COAF('W', "Coaf"),

    /**
     * Not Applicable No Relevant Enrichment Type
     */
    NOT_APPLICABLE_NO_RELEVANT_ENRICHMENT_TYPE('-', "Not Applicable No Relevant Enrichment Type");

    private final char wire;

    private final String description;

    DeferralEnrichmentType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<DeferralEnrichmentType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(LMTF);
            case '2' -> Optional.of(DATF);
            case '3' -> Optional.of(VOLO);
            case '4' -> Optional.of(FWAF);
            case '5' -> Optional.of(IDAF);
            case '6' -> Optional.of(VOLW);
            case '7' -> Optional.of(FULF);
            case '8' -> Optional.of(FULA);
            case '9' -> Optional.of(FULV);
            case 'V' -> Optional.of(FULJ);
            case 'W' -> Optional.of(COAF);
            case '-' -> Optional.of(NOT_APPLICABLE_NO_RELEVANT_ENRICHMENT_TYPE);
            default -> Optional.empty();
        };
    }
}
