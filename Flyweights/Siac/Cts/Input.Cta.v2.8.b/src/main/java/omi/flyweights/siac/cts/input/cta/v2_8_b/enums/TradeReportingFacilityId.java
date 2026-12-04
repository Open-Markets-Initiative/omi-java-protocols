package omi.flyweights.siac.cts.input.cta.v2_8_b.enums;

/**
 * Identifies the Participant with whom a Trade Reporting Facility (TRF) has been formed. Space-filled when TRF Not Applicable
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeReportingFacilityId {

    /**
     * Trf Not Applicable
     */
    TRF_NOT_APPLICABLE(' '),

    /**
     * Finra Adf
     */
    FINRA_ADF('d'),

    /**
     * Finra Nasdaq Trf Chicago
     */
    FINRA_NASDAQ_TRF_CHICAGO('B'),

    /**
     * Finra Nyse Trf
     */
    FINRA_NYSE_TRF('N'),

    /**
     * Finra Nasdaq Trf Carteret
     */
    FINRA_NASDAQ_TRF_CARTERET('T');

    private static final TradeReportingFacilityId[] BY_WIRE = new TradeReportingFacilityId[256];

    static {
        for (TradeReportingFacilityId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeReportingFacilityId(char wire) {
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
    public static TradeReportingFacilityId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
