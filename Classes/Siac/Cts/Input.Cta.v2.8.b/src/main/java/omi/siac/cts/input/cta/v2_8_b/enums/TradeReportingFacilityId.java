package omi.siac.cts.input.cta.v2_8_b.enums;

import java.util.Optional;

/**
 * Identifies the Participant with whom a Trade Reporting Facility (TRF) has been formed. Space-filled when TRF Not Applicable
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeReportingFacilityId {

    /**
     * Trf Not Applicable
     */
    TRF_NOT_APPLICABLE(' ', "Trf Not Applicable"),

    /**
     * Finra Adf
     */
    FINRA_ADF('d', "Finra Adf"),

    /**
     * Finra Nasdaq Trf Chicago
     */
    FINRA_NASDAQ_TRF_CHICAGO('B', "Finra Nasdaq Trf Chicago"),

    /**
     * Finra Nyse Trf
     */
    FINRA_NYSE_TRF('N', "Finra Nyse Trf"),

    /**
     * Finra Nasdaq Trf Carteret
     */
    FINRA_NASDAQ_TRF_CARTERET('T', "Finra Nasdaq Trf Carteret");

    private final char wire;

    private final String description;

    TradeReportingFacilityId(char wire, String description) {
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
    public static Optional<TradeReportingFacilityId> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(TRF_NOT_APPLICABLE);
            case 'd' -> Optional.of(FINRA_ADF);
            case 'B' -> Optional.of(FINRA_NASDAQ_TRF_CHICAGO);
            case 'N' -> Optional.of(FINRA_NYSE_TRF);
            case 'T' -> Optional.of(FINRA_NASDAQ_TRF_CARTERET);
            default -> Optional.empty();
        };
    }
}
