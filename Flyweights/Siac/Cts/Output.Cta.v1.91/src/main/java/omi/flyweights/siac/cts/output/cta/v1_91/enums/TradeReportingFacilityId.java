package omi.flyweights.siac.cts.output.cta.v1_91.enums;

/**
 * Identifies the Participant with whom a Trade Reporting Facility has been formed
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeReportingFacilityId {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * Inactive Value A
     */
    INACTIVE_VALUE_A('A'),

    /**
     * Finra Nasdaq Chicago
     */
    FINRA_NASDAQ_CHICAGO('B'),

    /**
     * Inactive Value C
     */
    INACTIVE_VALUE_C('C'),

    /**
     * Inactive Value D
     */
    INACTIVE_VALUE_D('D'),

    /**
     * Inactive Value I
     */
    INACTIVE_VALUE_I('I'),

    /**
     * Inactive Value J
     */
    INACTIVE_VALUE_J('J'),

    /**
     * Inactive Value K
     */
    INACTIVE_VALUE_K('K'),

    /**
     * Inactive Value M
     */
    INACTIVE_VALUE_M('M'),

    /**
     * Finra Nyse
     */
    FINRA_NYSE('N'),

    /**
     * Inactive Value P
     */
    INACTIVE_VALUE_P('P'),

    /**
     * Finra Nasdaq Carteret
     */
    FINRA_NASDAQ_CARTERET('T'),

    /**
     * Inactive Value V
     */
    INACTIVE_VALUE_V('V'),

    /**
     * Inactive Value W
     */
    INACTIVE_VALUE_W('W'),

    /**
     * Inactive Value X
     */
    INACTIVE_VALUE_X('X'),

    /**
     * Inactive Value Y
     */
    INACTIVE_VALUE_Y('Y'),

    /**
     * Inactive Value Z
     */
    INACTIVE_VALUE_Z('Z');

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
