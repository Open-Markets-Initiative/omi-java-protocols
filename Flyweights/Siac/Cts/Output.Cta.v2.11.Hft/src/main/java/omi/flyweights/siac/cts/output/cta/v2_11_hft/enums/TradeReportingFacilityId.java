package omi.flyweights.siac.cts.output.cta.v2_11_hft.enums;

/**
 * Identifies the Participant with whom a Trade Reporting Facility (TRF) has been formed. Space-filled
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeReportingFacilityId {

    /**
     * Trf Not Applicable
     */
    TRF_NOT_APPLICABLE(' '),

    /**
     * Not Currently Active A
     */
    NOT_CURRENTLY_ACTIVE_A('A'),

    /**
     * Finra Nasdaq Trf Chicago
     */
    FINRA_NASDAQ_TRF_CHICAGO('B'),

    /**
     * Not Currently Active C
     */
    NOT_CURRENTLY_ACTIVE_C('C'),

    /**
     * Not Currently Active D
     */
    NOT_CURRENTLY_ACTIVE_D('D'),

    /**
     * Not Currently Active I
     */
    NOT_CURRENTLY_ACTIVE_I('I'),

    /**
     * Not Currently Active J
     */
    NOT_CURRENTLY_ACTIVE_J('J'),

    /**
     * Not Currently Active K
     */
    NOT_CURRENTLY_ACTIVE_K('K'),

    /**
     * Not Currently Active M
     */
    NOT_CURRENTLY_ACTIVE_M('M'),

    /**
     * Finra Nyse Trf
     */
    FINRA_NYSE_TRF('N'),

    /**
     * Not Currently Active P
     */
    NOT_CURRENTLY_ACTIVE_P('P'),

    /**
     * Finra Nasdaq Trf Carteret
     */
    FINRA_NASDAQ_TRF_CARTERET('T'),

    /**
     * Not Currently Active V
     */
    NOT_CURRENTLY_ACTIVE_V('V'),

    /**
     * Not Currently Active W
     */
    NOT_CURRENTLY_ACTIVE_W('W'),

    /**
     * Not Currently Active X
     */
    NOT_CURRENTLY_ACTIVE_X('X'),

    /**
     * Not Currently Active Y
     */
    NOT_CURRENTLY_ACTIVE_Y('Y'),

    /**
     * Not Currently Active Z
     */
    NOT_CURRENTLY_ACTIVE_Z('Z');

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
